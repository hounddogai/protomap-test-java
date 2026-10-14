package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public record FilingTargetRequiredInvoiceRefRule(String message) implements FilingTargetRule {
    @Override
    public List<String> check(FilingTarget item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
