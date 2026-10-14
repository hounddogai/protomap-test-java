package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReceiptAgreementCodePrefixRule(String prefix) implements ReceiptAgreementRule {
    @Override
    public List<String> check(ReceiptAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
