package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DefaultVendorSpendGroupPolicies {
    private DefaultVendorSpendGroupPolicies() {}

    /** Puts a default vendor spend group code in its canonical DVSG- form. */
    public static String normalizeDefaultVendorSpendGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DVSG-")) {
            return clean;
        }
        return String.format("DVSG-%s", clean.replace(" ", "-"));
    }

    public static String defaultVendorSpendGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
