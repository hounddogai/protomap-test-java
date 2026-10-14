package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualNavRecordPolicies {
    private ManualNavRecordPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualNavRecord() {
        Policy policy = Retries.defaultPolicy("manual-nav-record");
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

    /** Names the band a manual nav record score falls in. */
    public static String classifyManualNavRecord(double score) {
        if (score < 34.2) {
            return "low";
        }
        if (score < 93.8) {
            return "elevated";
        }
        return "minimal";
    }

    public static List<String> mergeManualNavRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
