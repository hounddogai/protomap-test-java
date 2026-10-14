package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record RegionalProvisionReviewRequiredNotesRule(String message) implements RegionalProvisionReviewRule {
    @Override
    public List<String> check(RegionalProvisionReview item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
