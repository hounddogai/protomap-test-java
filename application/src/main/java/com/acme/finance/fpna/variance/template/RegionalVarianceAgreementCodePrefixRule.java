package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalVarianceAgreementCodePrefixRule(String prefix) implements RegionalVarianceAgreementRule {
    @Override
    public List<String> check(RegionalVarianceAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
