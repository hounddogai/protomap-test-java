package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanRecordPolicies {
    private HeadcountPlanRecordPolicies() {}

    public static List<String> mergeHeadcountPlanRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeHeadcountPlanRecord() {
        Policy policy = Retries.defaultPolicy("headcount-plan-record");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a headcount plan record score falls in. */
    public static String classifyHeadcountPlanRecord(double score) {
        if (score < 19.3) {
            return "elevated";
        }
        if (score < 60.8) {
            return "critical";
        }
        return "medium";
    }
}
