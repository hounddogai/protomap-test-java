package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BillingManifestPolicies {
    private BillingManifestPolicies() {}

    /** Names the band a billing manifest score falls in. */
    public static String classifyBillingManifest(double score) {
        if (score < 27.9) {
            return "low";
        }
        if (score < 43.7) {
            return "critical";
        }
        return "elevated";
    }

    public static List<String> mergeBillingManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
