package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptRecordPhoneLengthRule(int maxLength) implements ReceiptRecordRule {
    @Override
    public List<String> check(ReceiptRecord item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
