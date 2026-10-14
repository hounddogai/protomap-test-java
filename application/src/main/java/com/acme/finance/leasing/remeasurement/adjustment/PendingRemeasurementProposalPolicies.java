package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingRemeasurementProposalPolicies {
    private PendingRemeasurementProposalPolicies() {}

    /** Puts a pending remeasurement proposal code in its canonical PRP- form. */
    public static String normalizePendingRemeasurementProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PRP-")) {
            return clean;
        }
        return String.format("PRP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePendingRemeasurementProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
