package com.acme.finance.closeops.accrual.assignment;

import java.util.HashMap;

public final class GlobalAccrualAssignments {
    private GlobalAccrualAssignments() {}

    /** Starts a global accrual assignment in status open. */
    public static GlobalAccrualAssignment newGlobalAccrualAssignment(String code, String title) {
        return new GlobalAccrualAssignment(
                code,
                title,
                0.0,
                new HashMap<>(),
                0.0,
                "",
                "",
                0.0,
                "",
                "",
                GlobalAccrualAssignmentStatus.OPEN);
    }
}
