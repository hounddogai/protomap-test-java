package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRenewalAssignmentRequiredCounterpartyRule(
        String message) implements ScheduledRenewalAssignmentRule {
    @Override
    public List<String> check(ScheduledRenewalAssignment item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
