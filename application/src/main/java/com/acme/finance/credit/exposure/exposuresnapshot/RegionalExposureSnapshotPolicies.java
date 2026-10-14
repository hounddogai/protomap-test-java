package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalExposureSnapshotPolicies {
    private RegionalExposureSnapshotPolicies() {}

    public static List<String> mergeRegionalExposureSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a regional exposure snapshot code in its canonical RES- form. */
    public static String normalizeRegionalExposureSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RES-")) {
            return clean;
        }
        return String.format("RES-%s", clean.replace(" ", "-"));
    }
}
