package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolLedgerPolicies {
    private PoolLedgerPolicies() {}

    /** Puts a pool ledger code in its canonical PL- form. */
    public static String normalizePoolLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PL-")) {
            return clean;
        }
        return String.format("PL-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePoolLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
