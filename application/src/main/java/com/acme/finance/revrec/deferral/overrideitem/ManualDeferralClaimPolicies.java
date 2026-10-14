package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualDeferralClaimPolicies {
    private ManualDeferralClaimPolicies() {}

    public static int manualDeferralClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualDeferralClaim() {
        Policy policy = Retries.defaultPolicy("manual-deferral-claim");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeManualDeferralClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a manual deferral claim score falls in. */
    public static String classifyManualDeferralClaim(double score) {
        if (score < 19.8) {
            return "high";
        }
        if (score < 53.3) {
            return "ok";
        }
        if (score < 97.8) {
            return "low";
        }
        if (score < 99.2) {
            return "minimal";
        }
        return "medium";
    }
}
