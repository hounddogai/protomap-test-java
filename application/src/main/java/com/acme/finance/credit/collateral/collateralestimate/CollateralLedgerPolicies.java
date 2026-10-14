package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralLedgerPolicies {
    private CollateralLedgerPolicies() {}

    public static String collateralLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a collateral ledger code in its canonical CL- form. */
    public static String normalizeCollateralLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CL-")) {
            return clean;
        }
        return String.format("CL-%s", clean.replace(" ", "-"));
    }
}
