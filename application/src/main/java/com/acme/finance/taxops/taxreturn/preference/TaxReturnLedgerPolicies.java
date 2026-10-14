package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnLedgerPolicies {
    private TaxReturnLedgerPolicies() {}

    /** Names the band a tax return ledger score falls in. */
    public static String classifyTaxReturnLedger(double score) {
        if (score < 12.8) {
            return "watch";
        }
        if (score < 24.8) {
            return "medium";
        }
        if (score < 41.2) {
            return "low";
        }
        if (score < 46.8) {
            return "high";
        }
        return "minimal";
    }

    /** Puts a tax return ledger code in its canonical TRL- form. */
    public static String normalizeTaxReturnLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRL-")) {
            return clean;
        }
        return String.format("TRL-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTaxReturnLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
