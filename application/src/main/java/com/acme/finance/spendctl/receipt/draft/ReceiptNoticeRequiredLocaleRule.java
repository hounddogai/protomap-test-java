package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public record ReceiptNoticeRequiredLocaleRule(String message) implements ReceiptNoticeRule {
    @Override
    public List<String> check(ReceiptNotice item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
