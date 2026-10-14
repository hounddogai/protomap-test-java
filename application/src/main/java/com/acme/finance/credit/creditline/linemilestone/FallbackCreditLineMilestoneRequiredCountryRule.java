package com.acme.finance.credit.creditline.linemilestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackCreditLineMilestoneRequiredCountryRule(
        String message) implements FallbackCreditLineMilestoneRule {
    @Override
    public List<String> check(FallbackCreditLineMilestone item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
