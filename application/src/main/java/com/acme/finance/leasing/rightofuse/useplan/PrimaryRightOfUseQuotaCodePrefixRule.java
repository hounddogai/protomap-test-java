package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryRightOfUseQuotaCodePrefixRule(String prefix) implements PrimaryRightOfUseQuotaRule {
    @Override
    public List<String> check(PrimaryRightOfUseQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
