package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAuditApprovedGuardRule(double limit) implements GlobalFilingAuditRule {
    @Override
    public List<String> check(GlobalFilingAudit item) {
        if (item.isApproved() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while approved", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
