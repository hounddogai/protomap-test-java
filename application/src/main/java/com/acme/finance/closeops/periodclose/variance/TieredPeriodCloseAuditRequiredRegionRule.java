package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record TieredPeriodCloseAuditRequiredRegionRule(String message) implements TieredPeriodCloseAuditRule {
    @Override
    public List<String> check(TieredPeriodCloseAudit item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
