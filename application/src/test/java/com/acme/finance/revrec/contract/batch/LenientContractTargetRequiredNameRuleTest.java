package com.acme.finance.revrec.contract.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LenientContractTargetRequiredNameRule rule = new LenientContractTargetRequiredNameRule("lenient contract target needs a value");
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
