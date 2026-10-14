package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationAgreementRequiredInvoiceRefRule(
        String message) implements RegionalAllocationAgreementRule {
    @Override
    public List<String> check(RegionalAllocationAgreement item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
