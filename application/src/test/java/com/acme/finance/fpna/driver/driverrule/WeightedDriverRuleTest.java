package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedDriverRuleTest {
    @Test
    void startsInCreated() {
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("code-368", "name-383");
        assertEquals(WeightedDriverRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("code-368", "name-383");
        try {
            item.moveTo(WeightedDriverRuleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedDriverRuleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("code-368", "name-383");
        item.setStatus(WeightedDriverRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedDriverRuleStatus.CREATED), "move");
    }
}
