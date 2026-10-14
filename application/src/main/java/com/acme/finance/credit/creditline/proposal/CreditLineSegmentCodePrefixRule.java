package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLineSegmentCodePrefixRule(String prefix) implements CreditLineSegmentRule {
    @Override
    public List<String> check(CreditLineSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
