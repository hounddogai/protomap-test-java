package com.acme.finance.taxops.filing.estimate;

public final class FilingEstimates {
    private FilingEstimates() {}

    /** Starts a filing estimate in status planned. */
    public static FilingEstimate newFilingEstimate(String code, String name) {
        return new FilingEstimate(code, name, "", "", 0.0, FilingEstimateStatus.PLANNED);
    }
}
