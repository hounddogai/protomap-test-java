package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingLedgerRequiredRegionRule(String message) implements ScheduledFilingLedgerRule {
    @Override
    public List<String> check(ScheduledFilingLedger item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
