package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientDistributionManifestRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        LenientDistributionManifestRequiredReviewerRule rule = new LenientDistributionManifestRequiredReviewerRule("lenient distribution manifest needs an entry");
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
