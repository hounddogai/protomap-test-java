package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingEliminationSlotPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PendingEliminationSlotPrincipalRangeRule rule = new PendingEliminationSlotPrincipalRangeRule(4.3, 3790.5);
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("x", "y");
        item.setPrincipal(3792.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
