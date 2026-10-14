package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingQuotaCodePrefixRule(String prefix) implements RatingQuotaRule {
    @Override
    public List<String> check(RatingQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
