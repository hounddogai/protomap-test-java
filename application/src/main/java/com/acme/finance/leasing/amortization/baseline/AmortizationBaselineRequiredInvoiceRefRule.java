package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationBaselineRequiredInvoiceRefRule(String message) implements AmortizationBaselineRule {
    @Override
    public List<String> check(AmortizationBaseline item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
