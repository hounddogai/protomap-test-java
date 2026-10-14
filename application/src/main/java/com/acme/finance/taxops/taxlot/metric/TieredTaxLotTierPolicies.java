package com.acme.finance.taxops.taxlot.metric;

import java.util.List;
import java.util.Locale;

public final class TieredTaxLotTierPolicies {
    private TieredTaxLotTierPolicies() {}

    /** Puts a tiered tax lot tier code in its canonical TTLT- form. */
    public static String normalizeTieredTaxLotTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TTLT-")) {
            return clean;
        }
        return String.format("TTLT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 94865.0, in order. */
    public static int tieredTaxLotTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94865.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
