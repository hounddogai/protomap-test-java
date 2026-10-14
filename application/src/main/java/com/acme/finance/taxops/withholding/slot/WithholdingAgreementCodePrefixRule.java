package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingAgreementCodePrefixRule(String prefix) implements WithholdingAgreementRule {
    @Override
    public List<String> check(WithholdingAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
