package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFilingWindowPolicies {
    private RollingFilingWindowPolicies() {}

    public static List<String> mergeRollingFilingWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a rolling filing window code in its canonical RFW- form. */
    public static String normalizeRollingFilingWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFW-")) {
            return clean;
        }
        return String.format("RFW-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingFilingWindow() {
        Policy policy = Retries.defaultPolicy("rolling-filing-window");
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

    /** Names the band a rolling filing window score falls in. */
    public static String classifyRollingFilingWindow(double score) {
        if (score < 24.6) {
            return "minimal";
        }
        if (score < 60.7) {
            return "ok";
        }
        if (score < 62.2) {
            return "critical";
        }
        if (score < 67.6) {
            return "low";
        }
        return "medium";
    }
}
