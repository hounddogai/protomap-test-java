package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record ReceiptQuotaCodeLengthRule(int maxLength) implements ReceiptQuotaRule {
    @Override
    public List<String> check(ReceiptQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
