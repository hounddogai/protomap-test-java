package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultPolicyBreachGroupPolicies {
    private DefaultPolicyBreachGroupPolicies() {}

    /** Puts a default policy breach group code in its canonical DPBG- form. */
    public static String normalizeDefaultPolicyBreachGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DPBG-")) {
            return clean;
        }
        return String.format("DPBG-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeDefaultPolicyBreachGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultPolicyBreachGroup() {
        Policy policy = Retries.defaultPolicy("default-policy-breach-group");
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

    /** Names the band a default policy breach group score falls in. */
    public static String classifyDefaultPolicyBreachGroup(double score) {
        if (score < 28.2) {
            return "ok";
        }
        if (score < 31.7) {
            return "critical";
        }
        if (score < 90.1) {
            return "high";
        }
        if (score < 98.8) {
            return "watch";
        }
        return "medium";
    }
}
