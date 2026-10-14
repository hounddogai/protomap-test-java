package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptClaimLabelLengthRule(int maxLength) implements AdaptiveReceiptClaimRule {
    @Override
    public List<String> check(AdaptiveReceiptClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
