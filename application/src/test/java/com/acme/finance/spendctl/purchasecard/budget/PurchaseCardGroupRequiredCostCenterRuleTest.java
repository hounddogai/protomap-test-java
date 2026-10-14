package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardGroupRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        PurchaseCardGroupRequiredCostCenterRule rule = new PurchaseCardGroupRequiredCostCenterRule("purchase card group needs this field");
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
