package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record DeferralAuditRequiredTitleRule(String message) implements DeferralAuditRule {
    @Override
    public List<String> check(DeferralAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
