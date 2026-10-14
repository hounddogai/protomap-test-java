package com.acme.finance.credit.covenant.milestone;

import java.util.ArrayList;

public final class FallbackCovenantAssignments {
    private FallbackCovenantAssignments() {}

    /** Starts a fallback covenant assignment in status new. */
    public static FallbackCovenantAssignment newFallbackCovenantAssignment(String code, String label) {
        return new FallbackCovenantAssignment(
                code,
                label,
                0,
                "",
                0,
                0,
                "",
                0.0,
                new ArrayList<>(),
                FallbackCovenantAssignmentStatus.NEW);
    }
}
