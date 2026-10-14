package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record DeferralBaselineTimezoneLengthRule(int maxLength) implements DeferralBaselineRule {
    @Override
    public List<String> check(DeferralBaseline item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
