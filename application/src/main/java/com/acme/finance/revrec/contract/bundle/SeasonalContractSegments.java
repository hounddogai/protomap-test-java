package com.acme.finance.revrec.contract.bundle;

public final class SeasonalContractSegments {
    private SeasonalContractSegments() {}

    /** Starts a seasonal contract segment in status planned. */
    public static SeasonalContractSegment newSeasonalContractSegment(String code, String label) {
        return new SeasonalContractSegment(code, label, "", 0, 0.0, "", 0.0, SeasonalContractSegmentStatus.PLANNED);
    }
}
