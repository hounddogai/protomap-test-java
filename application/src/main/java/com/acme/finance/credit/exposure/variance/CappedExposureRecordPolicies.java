package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedExposureRecordPolicies {
    private CappedExposureRecordPolicies() {}

    public static List<String> mergeCappedExposureRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a capped exposure record score falls in. */
    public static String classifyCappedExposureRecord(double score) {
        if (score < 5.9) {
            return "ok";
        }
        if (score < 45.7) {
            return "minimal";
        }
        if (score < 93.1) {
            return "medium";
        }
        return "low";
    }

    public static double cappedExposureRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedExposureRecord() {
        Policy policy = Retries.defaultPolicy("capped-exposure-record");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
