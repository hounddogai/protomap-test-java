package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalContractQuotaPolicies {
    private GlobalContractQuotaPolicies() {}

    public static List<String> mergeGlobalContractQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a global contract quota code in its canonical GCQ- form. */
    public static String normalizeGlobalContractQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GCQ-")) {
            return clean;
        }
        return String.format("GCQ-%s", clean.replace(" ", "-"));
    }

    /** Names the band a global contract quota score falls in. */
    public static String classifyGlobalContractQuota(double score) {
        if (score < 76.8) {
            return "minimal";
        }
        if (score < 78.1) {
            return "ok";
        }
        return "watch";
    }
}
