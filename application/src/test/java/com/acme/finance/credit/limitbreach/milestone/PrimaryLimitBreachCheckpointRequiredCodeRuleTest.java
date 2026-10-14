package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryLimitBreachCheckpointRequiredCodeRule rule = new PrimaryLimitBreachCheckpointRequiredCodeRule("primary limit breach checkpoint needs an entry");
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
