package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveRightOfUseQuotaCodePrefixRule(String prefix) implements AdaptiveRightOfUseQuotaRule {
    @Override
    public List<String> check(AdaptiveRightOfUseQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
