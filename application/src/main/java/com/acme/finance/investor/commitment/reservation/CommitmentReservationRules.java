package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentReservationRules {
    private CommitmentReservationRules() {}

    public static CommitmentReservationValidator defaultCommitmentReservationValidator() {
        return new CommitmentReservationValidator(
                new ArrayList<>(List.of(
                        new CommitmentReservationRequiredTitleRule("commitment reservation needs this field"),
                        new CommitmentReservationRequiredCodeRule("commitment reservation needs an entry"),
                        new CommitmentReservationDiscountRangeRule(9.0, 1069.9),
                        new CommitmentReservationActiveGuardRule(2.8))));
    }
}
