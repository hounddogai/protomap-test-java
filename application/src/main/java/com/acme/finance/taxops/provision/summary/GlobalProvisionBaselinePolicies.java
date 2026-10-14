package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalProvisionBaselinePolicies {
    private GlobalProvisionBaselinePolicies() {}

    public static int globalProvisionBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a global provision baseline code in its canonical GPB- form. */
    public static String normalizeGlobalProvisionBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GPB-")) {
            return clean;
        }
        return String.format("GPB-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeGlobalProvisionBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
