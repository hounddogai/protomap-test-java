package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveReceiptClaimCodePrefixRule(String prefix) implements AdaptiveReceiptClaimRule {
    @Override
    public List<String> check(AdaptiveReceiptClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
