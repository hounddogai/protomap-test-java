package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyPoolManifestPolicies {
    private LegacyPoolManifestPolicies() {}

    public static String legacyPoolManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeLegacyPoolManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyPoolManifest() {
        Policy policy = Retries.defaultPolicy("legacy-pool-manifest");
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

    /** Names the band a legacy pool manifest score falls in. */
    public static String classifyLegacyPoolManifest(double score) {
        if (score < 26.6) {
            return "minimal";
        }
        if (score < 33.9) {
            return "watch";
        }
        if (score < 82.8) {
            return "critical";
        }
        if (score < 99.2) {
            return "low";
        }
        return "high";
    }
}
