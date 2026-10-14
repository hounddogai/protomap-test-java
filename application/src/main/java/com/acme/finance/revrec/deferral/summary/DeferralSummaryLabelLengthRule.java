package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;

public record DeferralSummaryLabelLengthRule(int maxLength) implements DeferralSummaryRule {
    @Override
    public List<String> check(DeferralSummary item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
