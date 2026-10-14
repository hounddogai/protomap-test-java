package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveReconciliationReservationRules {
    private AdaptiveReconciliationReservationRules() {}

    public static AdaptiveReconciliationReservationValidator defaultAdaptiveReconciliationReservationValidator() {
        return new AdaptiveReconciliationReservationValidator(
                new ArrayList<>(List.of(
                        new AdaptiveReconciliationReservationTitleLengthRule(64),
                        new AdaptiveReconciliationReservationRequiredTitleRule(
                                "adaptive reconciliation reservation needs an entry"),
                        new AdaptiveReconciliationReservationTaxRateRangeRule(4.0, 486.7))));
    }
}
