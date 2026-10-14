package com.acme.finance.taxops.taxreturn.returngroup;

public final class TaxReturnVariances {
    private TaxReturnVariances() {}

    /** Starts a tax return variance in status planned. */
    public static TaxReturnVariance newTaxReturnVariance(String code, String title) {
        return new TaxReturnVariance(code, title, 0.0, 0, "", "", "", 0.0, "", 0, TaxReturnVarianceStatus.PLANNED);
    }
}
