package com.acme.finance.leasing.amortization.audit;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAuditCostCenterLengthRule(int maxLength) implements AmortizationAuditRule {
    @Override
    public List<String> check(AmortizationAudit item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
