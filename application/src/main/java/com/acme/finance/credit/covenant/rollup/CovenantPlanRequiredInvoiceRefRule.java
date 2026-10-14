package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantPlanRequiredInvoiceRefRule(String message) implements CovenantPlanRule {
    @Override
    public List<String> check(CovenantPlan item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
