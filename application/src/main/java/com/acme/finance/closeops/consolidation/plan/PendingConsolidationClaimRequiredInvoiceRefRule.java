package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationClaimRequiredInvoiceRefRule(String message) implements PendingConsolidationClaimRule {
    @Override
    public List<String> check(PendingConsolidationClaim item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
