package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalCapitalCallMappingPolicies {
    private GlobalCapitalCallMappingPolicies() {}

    public static List<String> mergeGlobalCapitalCallMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalCapitalCallMapping() {
        Policy policy = Retries.defaultPolicy("global-capital-call-mapping");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a global capital call mapping score falls in. */
    public static String classifyGlobalCapitalCallMapping(double score) {
        if (score < 28.5) {
            return "critical";
        }
        if (score < 58.7) {
            return "minimal";
        }
        if (score < 83.1) {
            return "watch";
        }
        return "high";
    }
}
