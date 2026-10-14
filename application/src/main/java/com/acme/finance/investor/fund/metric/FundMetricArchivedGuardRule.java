package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public record FundMetricArchivedGuardRule(int limit) implements FundMetricRule {
    @Override
    public List<String> check(FundMetric item) {
        if (item.isArchived() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while archived", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
