package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedExposureRecordCodePrefixRule(String prefix) implements CappedExposureRecordRule {
    @Override
    public List<String> check(CappedExposureRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
