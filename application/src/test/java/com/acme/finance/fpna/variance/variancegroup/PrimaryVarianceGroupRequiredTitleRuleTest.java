package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVarianceGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryVarianceGroupRequiredTitleRule rule = new PrimaryVarianceGroupRequiredTitleRule("primary variance group needs this field");
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
