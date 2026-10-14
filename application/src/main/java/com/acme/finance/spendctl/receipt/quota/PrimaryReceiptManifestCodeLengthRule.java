package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptManifestCodeLengthRule(int maxLength) implements PrimaryReceiptManifestRule {
    @Override
    public List<String> check(PrimaryReceiptManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
