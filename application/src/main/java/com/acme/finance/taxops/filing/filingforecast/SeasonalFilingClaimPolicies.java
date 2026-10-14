package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingClaimPolicies {
    private SeasonalFilingClaimPolicies() {}

    public static List<String> mergeSeasonalFilingClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String seasonalFilingClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalFilingClaim() {
        Policy policy = Retries.defaultPolicy("seasonal-filing-claim");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a seasonal filing claim score falls in. */
    public static String classifySeasonalFilingClaim(double score) {
        if (score < 37.4) {
            return "watch";
        }
        if (score < 68.9) {
            return "low";
        }
        return "medium";
    }
}
