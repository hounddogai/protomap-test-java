package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record DeferralAuditRequiredCodeRule(String message) implements DeferralAuditRule {
    @Override
    public List<String> check(DeferralAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
