package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public record ReceiptDraftRequiredCodeRule(String message) implements ReceiptDraftRule {
    @Override
    public List<String> check(ReceiptDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
