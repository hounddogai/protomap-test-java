package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardRuleRequiredTitleRule(String message) implements PurchaseCardRuleRule {
    @Override
    public List<String> check(PurchaseCardRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
