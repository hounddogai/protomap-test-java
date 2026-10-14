package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationThresholdRequiredInvoiceRefRule(String message) implements ConsolidationThresholdRule {
    @Override
    public List<String> check(ConsolidationThreshold item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
