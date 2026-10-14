package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.HashMap;

public final class DefaultCashPositionAssignments {
    private DefaultCashPositionAssignments() {}

    /** Starts a default cash position assignment in status open. */
    public static DefaultCashPositionAssignment newDefaultCashPositionAssignment(String code, String label) {
        return new DefaultCashPositionAssignment(
                code,
                label,
                0.0,
                0.0,
                0.0,
                0,
                "",
                new HashMap<>(),
                DefaultCashPositionAssignmentStatus.OPEN);
    }
}
