package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralSnapshotPolicies {
    private CollateralSnapshotPolicies() {}

    public static List<String> mergeCollateralSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a collateral snapshot code in its canonical CS- form. */
    public static String normalizeCollateralSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CS-")) {
            return clean;
        }
        return String.format("CS-%s", clean.replace(" ", "-"));
    }
}
