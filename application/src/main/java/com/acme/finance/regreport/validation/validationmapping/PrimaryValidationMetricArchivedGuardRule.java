package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryValidationMetricArchivedGuardRule(double limit) implements PrimaryValidationMetricRule {
    @Override
    public List<String> check(PrimaryValidationMetric item) {
        if (item.isArchived() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while archived", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
