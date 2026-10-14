package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalSpendLimitBatchPolicies {
    private SeasonalSpendLimitBatchPolicies() {}

    public static int seasonalSpendLimitBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeSeasonalSpendLimitBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalSpendLimitBatch() {
        Policy policy = Retries.defaultPolicy("seasonal-spend-limit-batch");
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

    /** Puts a seasonal spend limit batch code in its canonical SSLB- form. */
    public static String normalizeSeasonalSpendLimitBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSLB-")) {
            return clean;
        }
        return String.format("SSLB-%s", clean.replace(" ", "-"));
    }
}
