package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachEntryPolicies {
    private PolicyBreachEntryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachEntry() {
        Policy policy = Retries.defaultPolicy("policy-breach-entry");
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

    /** Names the band a policy breach entry score falls in. */
    public static String classifyPolicyBreachEntry(double score) {
        if (score < 46.6) {
            return "minimal";
        }
        if (score < 62.5) {
            return "medium";
        }
        if (score < 81.1) {
            return "elevated";
        }
        return "low";
    }

    public static int policyBreachEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergePolicyBreachEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
