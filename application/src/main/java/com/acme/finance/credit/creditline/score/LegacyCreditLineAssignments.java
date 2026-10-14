package com.acme.finance.credit.creditline.score;

import java.util.HashMap;

public final class LegacyCreditLineAssignments {
    private LegacyCreditLineAssignments() {}

    /** Starts a legacy credit line assignment in status created. */
    public static LegacyCreditLineAssignment newLegacyCreditLineAssignment(String code, String name) {
        return new LegacyCreditLineAssignment(
                code,
                name,
                0.0,
                0.0,
                new HashMap<>(),
                0.0,
                LegacyCreditLineAssignmentStatus.CREATED);
    }
}
