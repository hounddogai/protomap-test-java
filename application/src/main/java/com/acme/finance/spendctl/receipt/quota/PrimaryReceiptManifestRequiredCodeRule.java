package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptManifestRequiredCodeRule(String message) implements PrimaryReceiptManifestRule {
    @Override
    public List<String> check(PrimaryReceiptManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
