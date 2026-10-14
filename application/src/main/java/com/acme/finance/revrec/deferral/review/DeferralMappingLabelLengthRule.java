package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record DeferralMappingLabelLengthRule(int maxLength) implements DeferralMappingRule {
    @Override
    public List<String> check(DeferralMapping item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
