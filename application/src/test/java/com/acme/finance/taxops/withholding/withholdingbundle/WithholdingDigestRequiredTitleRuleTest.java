package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WithholdingDigestRequiredTitleRule rule = new WithholdingDigestRequiredTitleRule("withholding digest needs an entry");
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
