package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public final class DeferralReservationRules {
    private DeferralReservationRules() {}

    public static DeferralReservationValidator defaultDeferralReservationValidator() {
        return new DeferralReservationValidator(
                new ArrayList<>(List.of(
                        new DeferralReservationChecksumLengthRule(16),
                        new DeferralReservationAmountRangeRule(1.3, 4086.2),
                        new DeferralReservationRequiredOwnerIdRule("deferral reservation needs a value"),
                        new DeferralReservationWindowRule(32),
                        new DeferralReservationApprovalLimitRangeRule(9.0, 2288.7),
                        new DeferralReservationOwnerIdLengthRule(86400))));
    }
}
