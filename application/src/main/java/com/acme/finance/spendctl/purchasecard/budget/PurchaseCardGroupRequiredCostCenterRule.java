package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardGroupRequiredCostCenterRule(String message) implements PurchaseCardGroupRule {
    @Override
    public List<String> check(PurchaseCardGroup item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
