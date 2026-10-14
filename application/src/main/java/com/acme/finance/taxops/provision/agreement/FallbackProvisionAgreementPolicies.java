package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackProvisionAgreementPolicies {
    private FallbackProvisionAgreementPolicies() {}

    public static List<String> mergeFallbackProvisionAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackProvisionAgreement() {
        Policy policy = Retries.defaultPolicy("fallback-provision-agreement");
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

    /** Names the band a fallback provision agreement score falls in. */
    public static String classifyFallbackProvisionAgreement(double score) {
        if (score < 11.4) {
            return "minimal";
        }
        if (score < 32.4) {
            return "low";
        }
        if (score < 96.8) {
            return "watch";
        }
        return "medium";
    }

    public static int fallbackProvisionAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
