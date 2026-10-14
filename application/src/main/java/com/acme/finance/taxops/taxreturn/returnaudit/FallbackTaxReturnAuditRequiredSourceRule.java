package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxReturnAuditRequiredSourceRule(String message) implements FallbackTaxReturnAuditRule {
    @Override
    public List<String> check(FallbackTaxReturnAudit item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
