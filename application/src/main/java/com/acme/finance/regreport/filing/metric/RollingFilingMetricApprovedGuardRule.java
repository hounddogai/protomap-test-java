package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingMetricApprovedGuardRule(int limit) implements RollingFilingMetricRule {
    @Override
    public List<String> check(RollingFilingMetric item) {
        if (item.isApproved() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while approved", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
