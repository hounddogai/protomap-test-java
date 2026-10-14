package com.acme.finance.revrec.deferral.notice;

import java.util.ArrayList;
import java.util.List;

public record StrictDeferralAuditTimezoneLengthRule(int maxLength) implements StrictDeferralAuditRule {
    @Override
    public List<String> check(StrictDeferralAudit item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
