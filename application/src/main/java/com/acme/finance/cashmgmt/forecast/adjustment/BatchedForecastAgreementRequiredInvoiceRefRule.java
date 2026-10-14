package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public record BatchedForecastAgreementRequiredInvoiceRefRule(String message) implements BatchedForecastAgreementRule {
    @Override
    public List<String> check(BatchedForecastAgreement item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
