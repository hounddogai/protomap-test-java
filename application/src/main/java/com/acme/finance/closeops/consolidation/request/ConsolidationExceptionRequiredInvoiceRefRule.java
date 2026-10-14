package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationExceptionRequiredInvoiceRefRule(String message) implements ConsolidationExceptionRule {
    @Override
    public List<String> check(ConsolidationException item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
