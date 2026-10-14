package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptClaimRequiredExternalRefRule(String message) implements AdaptiveReceiptClaimRule {
    @Override
    public List<String> check(AdaptiveReceiptClaim item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
