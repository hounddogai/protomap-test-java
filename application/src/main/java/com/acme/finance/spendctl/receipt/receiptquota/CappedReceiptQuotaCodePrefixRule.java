package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedReceiptQuotaCodePrefixRule(String prefix) implements CappedReceiptQuotaRule {
    @Override
    public List<String> check(CappedReceiptQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
