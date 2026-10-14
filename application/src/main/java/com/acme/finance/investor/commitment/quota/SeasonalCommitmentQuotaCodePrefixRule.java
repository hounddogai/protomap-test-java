package com.acme.finance.investor.commitment.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalCommitmentQuotaCodePrefixRule(String prefix) implements SeasonalCommitmentQuotaRule {
    @Override
    public List<String> check(SeasonalCommitmentQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
