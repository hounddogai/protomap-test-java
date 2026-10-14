package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualAccrualDigestPolicies {
    private ManualAccrualDigestPolicies() {}

    public static List<String> mergeManualAccrualDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a manual accrual digest score falls in. */
    public static String classifyManualAccrualDigest(double score) {
        if (score < 15.7) {
            return "minimal";
        }
        if (score < 46.8) {
            return "ok";
        }
        if (score < 54.4) {
            return "watch";
        }
        return "critical";
    }
}
