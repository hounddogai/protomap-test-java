package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedBankStatementDigestExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        CappedBankStatementDigestExposureRangeRule rule = new CappedBankStatementDigestExposureRangeRule(8.2, 4735.7);
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("x", "y");
        item.setExposure(4737.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
