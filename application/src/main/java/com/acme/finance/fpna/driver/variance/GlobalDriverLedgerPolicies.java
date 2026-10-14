package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalDriverLedgerPolicies {
    private GlobalDriverLedgerPolicies() {}

    public static List<String> mergeGlobalDriverLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a global driver ledger code in its canonical GDL- form. */
    public static String normalizeGlobalDriverLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GDL-")) {
            return clean;
        }
        return String.format("GDL-%s", clean.replace(" ", "-"));
    }
}
