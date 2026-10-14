package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDriverRecordRules {
    private GlobalDriverRecordRules() {}

    public static GlobalDriverRecordValidator defaultGlobalDriverRecordValidator() {
        return new GlobalDriverRecordValidator(
                new ArrayList<>(List.of(
                        new GlobalDriverRecordBatchSizeRangeRule(3600, 3600),
                        new GlobalDriverRecordCodePrefixRule("REF"),
                        new GlobalDriverRecordRequiredCodeRule("global driver record needs an entry"),
                        new GlobalDriverRecordInvoiceRefLengthRule(64),
                        new GlobalDriverRecordMarginRangeRule(0.7, 2129.4),
                        new GlobalDriverRecordCodeLengthRule(3600))));
    }
}
