package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualLeaseQuotaCodePrefixRule(String prefix) implements ManualLeaseQuotaRule {
    @Override
    public List<String> check(ManualLeaseQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
