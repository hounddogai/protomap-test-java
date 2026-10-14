package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDeferralAssignmentRequiredFiscalPeriodRule(
        String message) implements ScheduledDeferralAssignmentRule {
    @Override
    public List<String> check(ScheduledDeferralAssignment item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
