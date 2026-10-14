package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record RollingDeferralAuditRequiredCodeRule(String message) implements RollingDeferralAuditRule {
    @Override
    public List<String> check(RollingDeferralAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
