package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleQuotaPolicies {
    private ScheduleQuotaPolicies() {}

    /** Puts a schedule quota code in its canonical SQ- form. */
    public static String normalizeScheduleQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SQ-")) {
            return clean;
        }
        return String.format("SQ-%s", clean.replace(" ", "-"));
    }

    /** Names the band a schedule quota score falls in. */
    public static String classifyScheduleQuota(double score) {
        if (score < 41.4) {
            return "medium";
        }
        if (score < 58.6) {
            return "elevated";
        }
        if (score < 66.7) {
            return "high";
        }
        if (score < 77.3) {
            return "minimal";
        }
        return "low";
    }

    public static List<String> mergeScheduleQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduleQuota() {
        Policy policy = Retries.defaultPolicy("schedule-quota");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
