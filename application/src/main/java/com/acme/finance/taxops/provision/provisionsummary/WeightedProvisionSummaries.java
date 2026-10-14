package com.acme.finance.taxops.provision.provisionsummary;

public final class WeightedProvisionSummaries {
    private WeightedProvisionSummaries() {}

    /** Starts a weighted provision summary in status planned. */
    public static WeightedProvisionSummary newWeightedProvisionSummary(String code, String title) {
        return new WeightedProvisionSummary(
                code,
                title,
                0.0,
                "",
                "",
                0,
                "",
                0,
                0,
                WeightedProvisionSummaryStatus.PLANNED);
    }
}
