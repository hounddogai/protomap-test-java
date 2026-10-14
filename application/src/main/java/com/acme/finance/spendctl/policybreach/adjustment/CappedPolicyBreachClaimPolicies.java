package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedPolicyBreachClaimPolicies {
    private CappedPolicyBreachClaimPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedPolicyBreachClaim() {
        Policy policy = Retries.defaultPolicy("capped-policy-breach-claim");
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

    /** Puts a capped policy breach claim code in its canonical CPBC- form. */
    public static String normalizeCappedPolicyBreachClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPBC-")) {
            return clean;
        }
        return String.format("CPBC-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeCappedPolicyBreachClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a capped policy breach claim score falls in. */
    public static String classifyCappedPolicyBreachClaim(double score) {
        if (score < 42.8) {
            return "minimal";
        }
        if (score < 56.1) {
            return "medium";
        }
        if (score < 79.4) {
            return "low";
        }
        return "ok";
    }
}
