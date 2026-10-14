package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedForecastAgreementRules {
    private BatchedForecastAgreementRules() {}

    public static BatchedForecastAgreementValidator defaultBatchedForecastAgreementValidator() {
        return new BatchedForecastAgreementValidator(
                new ArrayList<>(List.of(
                        new BatchedForecastAgreementRequiredCodeRule("batched forecast agreement needs this field"),
                        new BatchedForecastAgreementBookingDateRangeRule(120, 1000),
                        new BatchedForecastAgreementRequiredTimezoneRule("batched forecast agreement needs a value"),
                        new BatchedForecastAgreementRequiredNameRule("batched forecast agreement needs an entry"),
                        new BatchedForecastAgreementRequiredInvoiceRefRule("batched forecast agreement needs an entry"))));
    }
}
