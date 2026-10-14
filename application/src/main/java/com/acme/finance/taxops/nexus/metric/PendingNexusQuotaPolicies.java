package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingNexusQuotaPolicies {
    private PendingNexusQuotaPolicies() {}

    /** Puts a pending nexus quota code in its canonical PNQ- form. */
    public static String normalizePendingNexusQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PNQ-")) {
            return clean;
        }
        return String.format("PNQ-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePendingNexusQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String pendingNexusQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
