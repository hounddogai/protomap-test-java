package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VarianceAgreementCodePrefixRule(String prefix) implements VarianceAgreementRule {
    @Override
    public List<String> check(VarianceAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
