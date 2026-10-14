package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionQuotaPolicies {
    private ProvisionQuotaPolicies() {}

    public static int provisionQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a provision quota code in its canonical PQ- form. */
    public static String normalizeProvisionQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PQ-")) {
            return clean;
        }
        return String.format("PQ-%s", clean.replace(" ", "-"));
    }

    /** Names the band a provision quota score falls in. */
    public static String classifyProvisionQuota(double score) {
        if (score < 7.6) {
            return "ok";
        }
        if (score < 21.6) {
            return "minimal";
        }
        if (score < 68.8) {
            return "low";
        }
        return "critical";
    }

    public static List<String> mergeProvisionQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
