package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record RollingDeferralAuditRequiredTitleRule(String message) implements RollingDeferralAuditRule {
    @Override
    public List<String> check(RollingDeferralAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
