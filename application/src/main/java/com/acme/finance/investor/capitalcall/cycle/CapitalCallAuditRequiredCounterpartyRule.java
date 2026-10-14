package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallAuditRequiredCounterpartyRule(String message) implements CapitalCallAuditRule {
    @Override
    public List<String> check(CapitalCallAudit item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
