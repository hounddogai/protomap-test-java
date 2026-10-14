package com.acme.finance.investor.capitalcall.window;

public final class CapitalCallAssignments {
    private CapitalCallAssignments() {}

    /** Starts a capital call assignment in status new. */
    public static CapitalCallAssignment newCapitalCallAssignment(String code, String name) {
        return new CapitalCallAssignment(code, name, 0, "", "", 0, 0, "", 0.0, CapitalCallAssignmentStatus.NEW);
    }
}
