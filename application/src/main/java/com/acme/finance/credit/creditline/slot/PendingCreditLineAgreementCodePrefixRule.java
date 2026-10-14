package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingCreditLineAgreementCodePrefixRule(String prefix) implements PendingCreditLineAgreementRule {
    @Override
    public List<String> check(PendingCreditLineAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
