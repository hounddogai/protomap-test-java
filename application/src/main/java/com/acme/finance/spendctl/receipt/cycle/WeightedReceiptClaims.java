package com.acme.finance.spendctl.receipt.cycle;

import java.util.HashMap;

public final class WeightedReceiptClaims {
    private WeightedReceiptClaims() {}

    /** Starts a weighted receipt claim in status planned. */
    public static WeightedReceiptClaim newWeightedReceiptClaim(String code, String name) {
        return new WeightedReceiptClaim(code, name, new HashMap<>(), 0, 0.0, WeightedReceiptClaimStatus.PLANNED);
    }
}
