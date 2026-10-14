package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardVarianceRequiredGlAccountRule(String message) implements PurchaseCardVarianceRule {
    @Override
    public List<String> check(PurchaseCardVariance item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
