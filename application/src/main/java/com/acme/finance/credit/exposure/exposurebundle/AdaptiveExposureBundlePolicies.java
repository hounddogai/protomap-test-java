package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveExposureBundlePolicies {
    private AdaptiveExposureBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveExposureBundle() {
        Policy policy = Retries.defaultPolicy("adaptive-exposure-bundle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeAdaptiveExposureBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a adaptive exposure bundle score falls in. */
    public static String classifyAdaptiveExposureBundle(double score) {
        if (score < 3.5) {
            return "medium";
        }
        if (score < 44.0) {
            return "high";
        }
        return "ok";
    }

    /** Puts a adaptive exposure bundle code in its canonical AEB- form. */
    public static String normalizeAdaptiveExposureBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AEB-")) {
            return clean;
        }
        return String.format("AEB-%s", clean.replace(" ", "-"));
    }
}
