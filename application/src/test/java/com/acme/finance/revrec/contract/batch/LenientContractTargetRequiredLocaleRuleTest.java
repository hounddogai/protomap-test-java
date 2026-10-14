package com.acme.finance.revrec.contract.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractTargetRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        LenientContractTargetRequiredLocaleRule rule = new LenientContractTargetRequiredLocaleRule("lenient contract target needs this field");
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
