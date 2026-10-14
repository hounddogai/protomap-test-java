package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverRuleRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PendingDriverRuleRequiredChecksumRule rule = new PendingDriverRuleRequiredChecksumRule("pending driver rule needs a value");
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
