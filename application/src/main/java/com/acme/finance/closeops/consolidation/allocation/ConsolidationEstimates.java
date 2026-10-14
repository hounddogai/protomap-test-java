package com.acme.finance.closeops.consolidation.allocation;

public final class ConsolidationEstimates {
    private ConsolidationEstimates() {}

    /** Starts a consolidation estimate in status planned. */
    public static ConsolidationEstimate newConsolidationEstimate(String code, String name) {
        return new ConsolidationEstimate(code, name, 0.0, 0.0, 0.0, 0.0, ConsolidationEstimateStatus.PLANNED);
    }
}
