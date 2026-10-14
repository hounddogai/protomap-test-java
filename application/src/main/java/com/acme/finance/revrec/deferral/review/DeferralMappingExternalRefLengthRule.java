package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record DeferralMappingExternalRefLengthRule(int maxLength) implements DeferralMappingRule {
    @Override
    public List<String> check(DeferralMapping item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
