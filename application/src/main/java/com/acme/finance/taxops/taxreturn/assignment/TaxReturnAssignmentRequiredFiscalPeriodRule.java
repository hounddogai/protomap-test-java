package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnAssignmentRequiredFiscalPeriodRule(String message) implements TaxReturnAssignmentRule {
    @Override
    public List<String> check(TaxReturnAssignment item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
