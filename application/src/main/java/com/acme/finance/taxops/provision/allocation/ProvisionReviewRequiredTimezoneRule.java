package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionReviewRequiredTimezoneRule(String message) implements ProvisionReviewRule {
    @Override
    public List<String> check(ProvisionReview item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
