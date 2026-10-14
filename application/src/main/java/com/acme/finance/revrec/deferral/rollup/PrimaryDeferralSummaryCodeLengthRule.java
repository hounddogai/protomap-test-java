package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralSummaryCodeLengthRule(int maxLength) implements PrimaryDeferralSummaryRule {
    @Override
    public List<String> check(PrimaryDeferralSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
