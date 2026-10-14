package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record ReceiptDigestRequiredEntityCodeRule(String message) implements ReceiptDigestRule {
    @Override
    public List<String> check(ReceiptDigest item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
