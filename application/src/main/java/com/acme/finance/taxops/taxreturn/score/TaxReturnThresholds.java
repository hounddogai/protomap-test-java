package com.acme.finance.taxops.taxreturn.score;

public final class TaxReturnThresholds {
    private TaxReturnThresholds() {}

    /** Starts a tax return threshold in status planned. */
    public static TaxReturnThreshold newTaxReturnThreshold(String code, String label) {
        return new TaxReturnThreshold(code, label, "", 0, 0, TaxReturnThresholdStatus.PLANNED);
    }
}
