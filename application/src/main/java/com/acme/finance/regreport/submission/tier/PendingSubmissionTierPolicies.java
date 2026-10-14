package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingSubmissionTierPolicies {
    private PendingSubmissionTierPolicies() {}

    /** Puts a pending submission tier code in its canonical PST- form. */
    public static String normalizePendingSubmissionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PST-")) {
            return clean;
        }
        return String.format("PST-%s", clean.replace(" ", "-"));
    }

    public static String pendingSubmissionTierBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergePendingSubmissionTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
