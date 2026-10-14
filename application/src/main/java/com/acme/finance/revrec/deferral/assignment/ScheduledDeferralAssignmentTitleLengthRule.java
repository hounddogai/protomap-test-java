package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDeferralAssignmentTitleLengthRule(int maxLength) implements ScheduledDeferralAssignmentRule {
    @Override
    public List<String> check(ScheduledDeferralAssignment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
