package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCollateralManifestLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        CappedCollateralManifestLedgerCodeLengthRule rule = new CappedCollateralManifestLedgerCodeLengthRule(64);
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("x", "y");
        item.setLedgerCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
