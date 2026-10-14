package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TaxLotVariancePolicies {
    private TaxLotVariancePolicies() {}

    public static String taxLotVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a tax lot variance code in its canonical TLV- form. */
    public static String normalizeTaxLotVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLV-")) {
            return clean;
        }
        return String.format("TLV-%s", clean.replace(" ", "-"));
    }
}
