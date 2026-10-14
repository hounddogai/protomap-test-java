package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLineQuotaCodePrefixRule(String prefix) implements CreditLineQuotaRule {
    @Override
    public List<String> check(CreditLineQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
