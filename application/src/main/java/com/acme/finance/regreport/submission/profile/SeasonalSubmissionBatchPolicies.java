package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalSubmissionBatchPolicies {
    private SeasonalSubmissionBatchPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalSubmissionBatch() {
        Policy policy = Retries.defaultPolicy("seasonal-submission-batch");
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

    /** Names the band a seasonal submission batch score falls in. */
    public static String classifySeasonalSubmissionBatch(double score) {
        if (score < 24.3) {
            return "elevated";
        }
        if (score < 59.0) {
            return "low";
        }
        return "ok";
    }

    public static List<String> mergeSeasonalSubmissionBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double seasonalSubmissionBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
