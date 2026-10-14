package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingNavExceptionPolicies {
    private PendingNavExceptionPolicies() {}

    public static List<String> mergePendingNavExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a pending nav exception code in its canonical PNE- form. */
    public static String normalizePendingNavExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PNE-")) {
            return clean;
        }
        return String.format("PNE-%s", clean.replace(" ", "-"));
    }
}
