package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record DeferralMappingRequiredLabelRule(String message) implements DeferralMappingRule {
    @Override
    public List<String> check(DeferralMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
