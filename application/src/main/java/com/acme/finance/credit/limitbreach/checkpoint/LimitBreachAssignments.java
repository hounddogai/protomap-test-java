package com.acme.finance.credit.limitbreach.checkpoint;

public final class LimitBreachAssignments {
    private LimitBreachAssignments() {}

    /** Starts a limit breach assignment in status idle. */
    public static LimitBreachAssignment newLimitBreachAssignment(String code, String name) {
        return new LimitBreachAssignment(
                code,
                name,
                0,
                0,
                "",
                0.0,
                "",
                "",
                "",
                false,
                "",
                LimitBreachAssignmentStatus.IDLE);
    }
}
