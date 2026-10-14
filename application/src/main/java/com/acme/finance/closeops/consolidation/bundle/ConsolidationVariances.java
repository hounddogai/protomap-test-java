package com.acme.finance.closeops.consolidation.bundle;

public final class ConsolidationVariances {
    private ConsolidationVariances() {}

    /** Starts a consolidation variance in status planned. */
    public static ConsolidationVariance newConsolidationVariance(String code, String label) {
        return new ConsolidationVariance(code, label, 0, 0.0, 0, 0.0, ConsolidationVarianceStatus.PLANNED);
    }
}
