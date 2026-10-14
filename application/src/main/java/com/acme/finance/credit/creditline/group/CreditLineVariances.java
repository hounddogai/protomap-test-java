package com.acme.finance.credit.creditline.group;

public final class CreditLineVariances {
    private CreditLineVariances() {}

    /** Starts a credit line variance in status planned. */
    public static CreditLineVariance newCreditLineVariance(String code, String name) {
        return new CreditLineVariance(code, name, "", "", 0, 0, 0.0, CreditLineVarianceStatus.PLANNED);
    }
}
