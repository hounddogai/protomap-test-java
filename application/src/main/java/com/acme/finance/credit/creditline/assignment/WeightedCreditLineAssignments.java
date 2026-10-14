package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;

public final class WeightedCreditLineAssignments {
    private WeightedCreditLineAssignments() {}

    /** Starts a weighted credit line assignment in status new. */
    public static WeightedCreditLineAssignment newWeightedCreditLineAssignment(String code, String title) {
        return new WeightedCreditLineAssignment(
                code,
                title,
                "",
                0.0,
                false,
                "",
                "",
                new ArrayList<>(),
                "",
                0.0,
                0,
                WeightedCreditLineAssignmentStatus.NEW);
    }
}
