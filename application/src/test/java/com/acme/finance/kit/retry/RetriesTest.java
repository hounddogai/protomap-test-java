package com.acme.finance.kit.retry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RetriesTest {
    @Test
    void stopsAtTheFirstSuccess() {
        Policy policy = new Policy(4, new ConstantBackoff(10));
        int used;
        try {
            used = policy.run(attempt -> attempt == 2);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(3, used, "attempts");
        assertEquals(40, policy.totalDelay(), "total delay");
    }
}
