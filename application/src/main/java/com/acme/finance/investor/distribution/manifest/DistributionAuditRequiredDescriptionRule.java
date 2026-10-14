package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public record DistributionAuditRequiredDescriptionRule(String message) implements DistributionAuditRule {
    @Override
    public List<String> check(DistributionAudit item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
