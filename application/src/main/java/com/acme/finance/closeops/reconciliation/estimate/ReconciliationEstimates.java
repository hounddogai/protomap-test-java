package com.acme.finance.closeops.reconciliation.estimate;

public final class ReconciliationEstimates {
    private ReconciliationEstimates() {}

    /** Starts a reconciliation estimate in status planned. */
    public static ReconciliationEstimate newReconciliationEstimate(String code, String label) {
        return new ReconciliationEstimate(code, label, 0, 0, 0, ReconciliationEstimateStatus.PLANNED);
    }
}
