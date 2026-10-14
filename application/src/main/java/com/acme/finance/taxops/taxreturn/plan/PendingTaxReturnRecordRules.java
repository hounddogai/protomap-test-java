package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public final class PendingTaxReturnRecordRules {
    private PendingTaxReturnRecordRules() {}

    public static PendingTaxReturnRecordValidator defaultPendingTaxReturnRecordValidator() {
        return new PendingTaxReturnRecordValidator(
                new ArrayList<>(List.of(
                        new PendingTaxReturnRecordTitleLengthRule(1000),
                        new PendingTaxReturnRecordRequiredPhoneRule("pending tax return record needs an entry"),
                        new PendingTaxReturnRecordAllowedPhoneRule(new ArrayList<>(List.of("lenient", "tiered", "batched"))),
                        new PendingTaxReturnRecordRequiredTitleRule("pending tax return record needs this field"),
                        new PendingTaxReturnRecordRequiredCodeRule("pending tax return record needs a value"),
                        new PendingTaxReturnRecordCodePrefixRule("X"))));
    }
}
