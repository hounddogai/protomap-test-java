package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseAuditRequiredLocaleRule(String message) implements LegacyRightOfUseAuditRule {
    @Override
    public List<String> check(LegacyRightOfUseAudit item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
