package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LeaseBundlePolicies {
    private LeaseBundlePolicies() {}

    public static List<String> mergeLeaseBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a lease bundle score falls in. */
    public static String classifyLeaseBundle(double score) {
        if (score < 6.6) {
            return "ok";
        }
        if (score < 34.7) {
            return "medium";
        }
        return "watch";
    }
}
