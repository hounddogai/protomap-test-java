package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachSnapshotPolicies {
    private LimitBreachSnapshotPolicies() {}

    public static List<String> mergeLimitBreachSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a limit breach snapshot code in its canonical LBS- form. */
    public static String normalizeLimitBreachSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBS-")) {
            return clean;
        }
        return String.format("LBS-%s", clean.replace(" ", "-"));
    }
}
