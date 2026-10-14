package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionCycleReviewerLengthRule(int maxLength) implements PendingProvisionCycleRule {
    @Override
    public List<String> check(PendingProvisionCycle item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
