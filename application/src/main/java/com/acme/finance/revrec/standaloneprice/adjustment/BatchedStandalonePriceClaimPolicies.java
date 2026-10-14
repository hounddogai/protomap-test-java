package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedStandalonePriceClaimPolicies {
    private BatchedStandalonePriceClaimPolicies() {}

    /** Puts a batched standalone price claim code in its canonical BSPC- form. */
    public static String normalizeBatchedStandalonePriceClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSPC-")) {
            return clean;
        }
        return String.format("BSPC-%s", clean.replace(" ", "-"));
    }

    public static String batchedStandalonePriceClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
