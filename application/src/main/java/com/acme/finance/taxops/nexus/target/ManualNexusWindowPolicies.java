package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualNexusWindowPolicies {
    private ManualNexusWindowPolicies() {}

    public static double manualNexusWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualNexusWindow() {
        Policy policy = Retries.defaultPolicy("manual-nexus-window");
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

    /** Names the band a manual nexus window score falls in. */
    public static String classifyManualNexusWindow(double score) {
        if (score < 13.2) {
            return "critical";
        }
        if (score < 14.2) {
            return "minimal";
        }
        if (score < 99.4) {
            return "ok";
        }
        return "medium";
    }

    public static List<String> mergeManualNexusWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
