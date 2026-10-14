package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryAllocationProfilePolicies {
    private PrimaryAllocationProfilePolicies() {}

    /** Puts a primary allocation profile code in its canonical PAP- form. */
    public static String normalizePrimaryAllocationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PAP-")) {
            return clean;
        }
        return String.format("PAP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryAllocationProfile() {
        Policy policy = Retries.defaultPolicy("primary-allocation-profile");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a primary allocation profile score falls in. */
    public static String classifyPrimaryAllocationProfile(double score) {
        if (score < 60.7) {
            return "minimal";
        }
        if (score < 87.5) {
            return "medium";
        }
        if (score < 95.7) {
            return "high";
        }
        return "watch";
    }

    public static List<String> mergePrimaryAllocationProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
