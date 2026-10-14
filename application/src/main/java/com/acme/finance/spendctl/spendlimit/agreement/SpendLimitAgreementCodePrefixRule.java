package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitAgreementCodePrefixRule(String prefix) implements SpendLimitAgreementRule {
    @Override
    public List<String> check(SpendLimitAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
