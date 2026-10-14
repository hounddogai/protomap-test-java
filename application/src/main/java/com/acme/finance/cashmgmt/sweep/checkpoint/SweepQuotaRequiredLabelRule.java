package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record SweepQuotaRequiredLabelRule(String message) implements SweepQuotaRule {
    @Override
    public List<String> check(SweepQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
