package com.acme.finance.revrec.standaloneprice.estimate;

public final class StandalonePriceEstimates {
    private StandalonePriceEstimates() {}

    /** Starts a standalone price estimate in status requested. */
    public static StandalonePriceEstimate newStandalonePriceEstimate(String code, String label) {
        return new StandalonePriceEstimate(
                code,
                label,
                "",
                0,
                false,
                0,
                0,
                "",
                "",
                StandalonePriceEstimateStatus.REQUESTED);
    }
}
