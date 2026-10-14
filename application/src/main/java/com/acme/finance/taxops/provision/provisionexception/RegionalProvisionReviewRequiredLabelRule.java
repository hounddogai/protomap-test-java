package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record RegionalProvisionReviewRequiredLabelRule(String message) implements RegionalProvisionReviewRule {
    @Override
    public List<String> check(RegionalProvisionReview item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
