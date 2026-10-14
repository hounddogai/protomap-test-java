package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCashPositionRequestRules {
    private AdaptiveCashPositionRequestRules() {}

    public static AdaptiveCashPositionRequestValidator defaultAdaptiveCashPositionRequestValidator() {
        return new AdaptiveCashPositionRequestValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCashPositionRequestRequiredCodeRule("adaptive cash position request needs a value"),
                        new AdaptiveCashPositionRequestRequiredDescriptionRule("adaptive cash position request needs an entry"),
                        new AdaptiveCashPositionRequestFxRateRangeRule(8.4, 345.1))));
    }
}
