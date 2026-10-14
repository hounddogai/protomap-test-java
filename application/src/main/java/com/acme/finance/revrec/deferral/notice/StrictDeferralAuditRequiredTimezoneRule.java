package com.acme.finance.revrec.deferral.notice;

import java.util.ArrayList;
import java.util.List;

public record StrictDeferralAuditRequiredTimezoneRule(String message) implements StrictDeferralAuditRule {
    @Override
    public List<String> check(StrictDeferralAudit item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
