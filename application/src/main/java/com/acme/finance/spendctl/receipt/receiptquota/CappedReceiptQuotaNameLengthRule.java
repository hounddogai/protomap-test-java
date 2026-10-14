package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.ArrayList;
import java.util.List;

public record CappedReceiptQuotaNameLengthRule(int maxLength) implements CappedReceiptQuotaRule {
    @Override
    public List<String> check(CappedReceiptQuota item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
