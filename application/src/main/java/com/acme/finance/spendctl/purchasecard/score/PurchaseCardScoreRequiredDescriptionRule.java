package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardScoreRequiredDescriptionRule(String message) implements PurchaseCardScoreRule {
    @Override
    public List<String> check(PurchaseCardScore item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
