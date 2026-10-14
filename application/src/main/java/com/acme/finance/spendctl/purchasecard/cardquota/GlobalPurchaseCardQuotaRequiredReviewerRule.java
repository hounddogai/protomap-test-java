package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record GlobalPurchaseCardQuotaRequiredReviewerRule(String message) implements GlobalPurchaseCardQuotaRule {
    @Override
    public List<String> check(GlobalPurchaseCardQuota item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
