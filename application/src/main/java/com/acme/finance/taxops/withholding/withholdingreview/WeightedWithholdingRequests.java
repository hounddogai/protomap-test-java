package com.acme.finance.taxops.withholding.withholdingreview;

public final class WeightedWithholdingRequests {
    private WeightedWithholdingRequests() {}

    /** Starts a weighted withholding request in status open. */
    public static WeightedWithholdingRequest newWeightedWithholdingRequest(String code, String title) {
        return new WeightedWithholdingRequest(code, title, "", 0.0, "", WeightedWithholdingRequestStatus.OPEN);
    }
}
