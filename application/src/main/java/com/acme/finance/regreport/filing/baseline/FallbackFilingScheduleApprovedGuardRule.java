package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackFilingScheduleApprovedGuardRule(int limit) implements FallbackFilingScheduleRule {
    @Override
    public List<String> check(FallbackFilingSchedule item) {
        if (item.isApproved() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while approved", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
