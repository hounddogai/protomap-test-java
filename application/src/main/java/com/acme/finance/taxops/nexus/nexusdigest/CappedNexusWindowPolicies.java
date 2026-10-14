package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedNexusWindowPolicies {
    private CappedNexusWindowPolicies() {}

    public static double cappedNexusWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.1;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeCappedNexusWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a capped nexus window score falls in. */
    public static String classifyCappedNexusWindow(double score) {
        if (score < 1.2) {
            return "watch";
        }
        if (score < 17.0) {
            return "low";
        }
        if (score < 77.1) {
            return "ok";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedNexusWindow() {
        Policy policy = Retries.defaultPolicy("capped-nexus-window");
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
}
