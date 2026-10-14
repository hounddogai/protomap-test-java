package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseAgreementCodePrefixRule(String prefix) implements RightOfUseAgreementRule {
    @Override
    public List<String> check(RightOfUseAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
