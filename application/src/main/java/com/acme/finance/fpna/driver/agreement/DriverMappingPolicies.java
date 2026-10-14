package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DriverMappingPolicies {
    private DriverMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDriverMapping() {
        Policy policy = Retries.defaultPolicy("driver-mapping");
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

    public static String driverMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a driver mapping score falls in. */
    public static String classifyDriverMapping(double score) {
        if (score < 48.8) {
            return "watch";
        }
        if (score < 70.0) {
            return "ok";
        }
        if (score < 90.2) {
            return "minimal";
        }
        if (score < 98.6) {
            return "low";
        }
        return "critical";
    }

    public static List<String> mergeDriverMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
