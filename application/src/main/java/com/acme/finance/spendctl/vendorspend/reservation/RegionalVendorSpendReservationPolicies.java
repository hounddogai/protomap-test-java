package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalVendorSpendReservationPolicies {
    private RegionalVendorSpendReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 3092.0, in order. */
    public static int regionalVendorSpendReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3092.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a regional vendor spend reservation code in its canonical RVSR- form. */
    public static String normalizeRegionalVendorSpendReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RVSR-")) {
            return clean;
        }
        return String.format("RVSR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRegionalVendorSpendReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
