package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnRecordRules {
    private TaxReturnRecordRules() {}

    public static TaxReturnRecordValidator defaultTaxReturnRecordValidator() {
        return new TaxReturnRecordValidator(
                new ArrayList<>(List.of(
                        new TaxReturnRecordAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new TaxReturnRecordRequiredExternalRefRule("tax return record needs a value"),
                        new TaxReturnRecordLabelLengthRule(1000),
                        new TaxReturnRecordRequiredLabelRule("tax return record needs this field"),
                        new TaxReturnRecordCodeLengthRule(120),
                        new TaxReturnRecordRequiredCodeRule("tax return record needs this field"))));
    }
}
