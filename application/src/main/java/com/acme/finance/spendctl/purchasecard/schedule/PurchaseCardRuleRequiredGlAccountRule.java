package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardRuleRequiredGlAccountRule(String message) implements PurchaseCardRuleRule {
    @Override
    public List<String> check(PurchaseCardRule item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
