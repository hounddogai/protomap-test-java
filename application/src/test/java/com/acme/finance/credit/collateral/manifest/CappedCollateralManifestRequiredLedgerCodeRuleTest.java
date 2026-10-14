package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCollateralManifestRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        CappedCollateralManifestRequiredLedgerCodeRule rule = new CappedCollateralManifestRequiredLedgerCodeRule("capped collateral manifest needs this field");
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
