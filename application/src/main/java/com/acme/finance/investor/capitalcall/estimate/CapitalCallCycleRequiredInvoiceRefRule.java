package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallCycleRequiredInvoiceRefRule(String message) implements CapitalCallCycleRule {
    @Override
    public List<String> check(CapitalCallCycle item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
