package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public final class BatchedTaxLotMetricRules {
    private BatchedTaxLotMetricRules() {}

    public static BatchedTaxLotMetricValidator defaultBatchedTaxLotMetricValidator() {
        return new BatchedTaxLotMetricValidator(
                new ArrayList<>(List.of(
                        new BatchedTaxLotMetricExposureRangeRule(8.6, 1957.3),
                        new BatchedTaxLotMetricLabelLengthRule(86400),
                        new BatchedTaxLotMetricCodeLengthRule(255),
                        new BatchedTaxLotMetricAllowedPhoneRule(new ArrayList<>()))));
    }
}
