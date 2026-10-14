package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardGroupCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        PurchaseCardGroupCostCenterLengthRule rule = new PurchaseCardGroupCostCenterLengthRule(80);
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("x", "y");
        item.setCostCenter("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
