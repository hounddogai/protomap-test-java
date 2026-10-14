package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPlanVersionNoticePolicies {
    private TieredPlanVersionNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPlanVersionNotice() {
        Policy policy = Retries.defaultPolicy("tiered-plan-version-notice");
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

    /** Puts a tiered plan version notice code in its canonical TPVN- form. */
    public static String normalizeTieredPlanVersionNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPVN-")) {
            return clean;
        }
        return String.format("TPVN-%s", clean.replace(" ", "-"));
    }

    /** Names the band a tiered plan version notice score falls in. */
    public static String classifyTieredPlanVersionNotice(double score) {
        if (score < 61.0) {
            return "elevated";
        }
        if (score < 66.9) {
            return "low";
        }
        if (score < 71.2) {
            return "watch";
        }
        return "ok";
    }

    public static List<String> mergeTieredPlanVersionNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
