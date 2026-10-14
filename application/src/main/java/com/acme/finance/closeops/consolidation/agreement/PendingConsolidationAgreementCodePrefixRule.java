package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingConsolidationAgreementCodePrefixRule(String prefix) implements PendingConsolidationAgreementRule {
    @Override
    public List<String> check(PendingConsolidationAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
