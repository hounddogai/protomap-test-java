package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public record RegionalProvisionExceptionRequiredReviewerRule(String message) implements RegionalProvisionExceptionRule {
    @Override
    public List<String> check(RegionalProvisionException item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
