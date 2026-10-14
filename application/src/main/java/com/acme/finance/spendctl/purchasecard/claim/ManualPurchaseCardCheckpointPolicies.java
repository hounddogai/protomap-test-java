package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualPurchaseCardCheckpointPolicies {
    private ManualPurchaseCardCheckpointPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualPurchaseCardCheckpoint() {
        Policy policy = Retries.defaultPolicy("manual-purchase-card-checkpoint");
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

    public static List<String> mergeManualPurchaseCardCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a manual purchase card checkpoint score falls in. */
    public static String classifyManualPurchaseCardCheckpoint(double score) {
        if (score < 2.7) {
            return "low";
        }
        if (score < 46.0) {
            return "high";
        }
        if (score < 85.8) {
            return "medium";
        }
        if (score < 92.1) {
            return "elevated";
        }
        return "watch";
    }
}
