package com.acme.finance.regreport.filing.score;

import java.util.HashMap;

public final class FilingEstimates {
    private FilingEstimates() {}

    /** Starts a filing estimate in status planned. */
    public static FilingEstimate newFilingEstimate(String code, String title) {
        return new FilingEstimate(code, title, "", "", new HashMap<>(), "", "", 0, FilingEstimateStatus.PLANNED);
    }
}
