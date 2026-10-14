package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotReservationPolicies {
    private TaxLotReservationPolicies() {}

    public static int taxLotReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static List<String> mergeTaxLotReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a tax lot reservation code in its canonical TLR- form. */
    public static String normalizeTaxLotReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLR-")) {
            return clean;
        }
        return String.format("TLR-%s", clean.replace(" ", "-"));
    }
}
