package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionCheckpointRules {
    private CashPositionCheckpointRules() {}

    public static CashPositionCheckpointValidator defaultCashPositionCheckpointValidator() {
        return new CashPositionCheckpointValidator(
                new ArrayList<>(List.of(
                        new CashPositionCheckpointCodeLengthRule(80),
                        new CashPositionCheckpointTaxRateRangeRule(3.7, 3122.8),
                        new CashPositionCheckpointCodePrefixRule("REF"),
                        new CashPositionCheckpointBookingDateRangeRule(1000, 86400))));
    }
}
