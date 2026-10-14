package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptRequestCodeLengthRule(int maxLength) implements AdaptiveReceiptRequestRule {
    @Override
    public List<String> check(AdaptiveReceiptRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
