package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingManifestRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        WithholdingManifestRequiredChecksumRule rule = new WithholdingManifestRequiredChecksumRule("withholding manifest needs an entry");
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
