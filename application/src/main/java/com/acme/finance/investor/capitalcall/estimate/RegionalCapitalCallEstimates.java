package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.HashMap;

public final class RegionalCapitalCallEstimates {
    private RegionalCapitalCallEstimates() {}

    /** Starts a regional capital call estimate in status created. */
    public static RegionalCapitalCallEstimate newRegionalCapitalCallEstimate(String code, String title) {
        return new RegionalCapitalCallEstimate(
                code,
                title,
                "",
                new ArrayList<>(),
                new HashMap<>(),
                0,
                0.0,
                "",
                "",
                0,
                "",
                RegionalCapitalCallEstimateStatus.CREATED);
    }
}
