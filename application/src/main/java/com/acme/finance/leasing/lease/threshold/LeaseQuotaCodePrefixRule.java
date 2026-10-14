package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LeaseQuotaCodePrefixRule(String prefix) implements LeaseQuotaRule {
    @Override
    public List<String> check(LeaseQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
