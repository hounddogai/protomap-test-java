package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingManifestRequiredCodeRule rule = new WithholdingManifestRequiredCodeRule("withholding manifest needs a value");
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
