package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public record DistributionAuditRequiredCodeRule(String message) implements DistributionAuditRule {
    @Override
    public List<String> check(DistributionAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
