package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public final class LenientCashPositionTargetRules {
    private LenientCashPositionTargetRules() {}

    public static LenientCashPositionTargetValidator defaultLenientCashPositionTargetValidator() {
        return new LenientCashPositionTargetValidator(
                new ArrayList<>(List.of(
                        new LenientCashPositionTargetCodeLengthRule(86400),
                        new LenientCashPositionTargetRetriesRangeRule(1000, 3600),
                        new LenientCashPositionTargetRequiredInvoiceRefRule("lenient cash position target needs a value"),
                        new LenientCashPositionTargetAllowedInvoiceRefRule(new ArrayList<>(List.of("rolling"))),
                        new LenientCashPositionTargetRequiredLabelRule("lenient cash position target needs a value"),
                        new LenientCashPositionTargetMarginRangeRule(9.2, 1745.2))));
    }
}
