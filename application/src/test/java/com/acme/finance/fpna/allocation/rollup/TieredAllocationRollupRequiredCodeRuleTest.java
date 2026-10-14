package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAllocationRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredAllocationRollupRequiredCodeRule rule = new TieredAllocationRollupRequiredCodeRule("tiered allocation rollup needs a value");
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
