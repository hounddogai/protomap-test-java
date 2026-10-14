package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record GlobalPurchaseCardQuotaReviewerLengthRule(int maxLength) implements GlobalPurchaseCardQuotaRule {
    @Override
    public List<String> check(GlobalPurchaseCardQuota item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
