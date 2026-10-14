package com.acme.finance.leasing.amortization.audit;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAuditRequiredCostCenterRule(String message) implements AmortizationAuditRule {
    @Override
    public List<String> check(AmortizationAudit item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
