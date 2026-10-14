package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.List;

public record FallbackReceiptQuotaReviewerLengthRule(int maxLength) implements FallbackReceiptQuotaRule {
    @Override
    public List<String> check(FallbackReceiptQuota item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
