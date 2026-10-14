package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxReturnAuditRequiredTitleRule(String message) implements FallbackTaxReturnAuditRule {
    @Override
    public List<String> check(FallbackTaxReturnAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
