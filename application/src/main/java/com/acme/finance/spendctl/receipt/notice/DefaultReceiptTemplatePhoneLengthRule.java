package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptTemplatePhoneLengthRule(int maxLength) implements DefaultReceiptTemplateRule {
    @Override
    public List<String> check(DefaultReceiptTemplate item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
