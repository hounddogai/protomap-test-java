package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureAllocationPolicies {
    private ExposureAllocationPolicies() {}

    public static List<String> mergeExposureAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a exposure allocation score falls in. */
    public static String classifyExposureAllocation(double score) {
        if (score < 3.6) {
            return "low";
        }
        if (score < 4.7) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeExposureAllocation() {
        Policy policy = Retries.defaultPolicy("exposure-allocation");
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

    /** Puts a exposure allocation code in its canonical EA- form. */
    public static String normalizeExposureAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EA-")) {
            return clean;
        }
        return String.format("EA-%s", clean.replace(" ", "-"));
    }
}
