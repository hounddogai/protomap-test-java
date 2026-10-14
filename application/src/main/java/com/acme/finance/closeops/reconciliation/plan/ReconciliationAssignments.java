package com.acme.finance.closeops.reconciliation.plan;

public final class ReconciliationAssignments {
    private ReconciliationAssignments() {}

    /** Starts a reconciliation assignment in status planned. */
    public static ReconciliationAssignment newReconciliationAssignment(String code, String name) {
        return new ReconciliationAssignment(code, name, "", "", 0.0, "", ReconciliationAssignmentStatus.PLANNED);
    }
}
