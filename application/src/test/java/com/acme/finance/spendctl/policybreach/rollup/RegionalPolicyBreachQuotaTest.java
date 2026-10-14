package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPolicyBreachQuotaTest {
    @Test
    void startsInCreated() {
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("code-148", "title-497");
        assertEquals(RegionalPolicyBreachQuotaStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("code-148", "title-497");
        try {
            item.moveTo(RegionalPolicyBreachQuotaStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalPolicyBreachQuotaStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("code-148", "title-497");
        item.setStatus(RegionalPolicyBreachQuotaStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalPolicyBreachQuotaStatus.CREATED), "move");
    }
}
