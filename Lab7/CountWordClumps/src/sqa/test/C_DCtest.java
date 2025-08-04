package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import sqa.main.CountWordClumps;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class C_DCtest {
	
	//ธัญชนก กุมภะ 663380506-1

    static Stream<Arguments> provideClumpTestCases() {
        return Stream.of(
            Arguments.arguments(null, 0),           // TC01: nums = null
            Arguments.of(new int[]{}, 0),           // TC02: nums = []
            Arguments.of(new int[]{1, 1, 1, 2, 2}, 2),  // TC03: nums = [1,1,1,2,2]
            Arguments.of(new int[]{0,1,1,1,2,2,3}, 2) // TC04: nums = [0,1,1,1,2,2,3]
           
        );
    }

    @ParameterizedTest
    @MethodSource("provideClumpTestCases")
    void testCountClumps(int[] nums, int expected) {
        assertEquals(expected, CountWordClumps.countClumps(nums));
    }
}

