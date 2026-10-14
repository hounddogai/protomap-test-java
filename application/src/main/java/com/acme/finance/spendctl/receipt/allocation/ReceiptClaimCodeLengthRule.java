package com.acme.finance.spendctl.receipt.allocation;

import java.util.ArrayList;
import java.util.List;

public record ReceiptClaimCodeLengthRule(int maxLength) implements ReceiptClaimRule {
    @Override
    public List<String> check(ReceiptClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
