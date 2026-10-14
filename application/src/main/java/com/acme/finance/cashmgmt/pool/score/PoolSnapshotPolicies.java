package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolSnapshotPolicies {
    private PoolSnapshotPolicies() {}

    /** Puts a pool snapshot code in its canonical PS- form. */
    public static String normalizePoolSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PS-")) {
            return clean;
        }
        return String.format("PS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePoolSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
