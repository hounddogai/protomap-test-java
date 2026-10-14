package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientEliminationAuditPolicies {
    private LenientEliminationAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientEliminationAudit() {
        Policy policy = Retries.defaultPolicy("lenient-elimination-audit");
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

    public static List<String> mergeLenientEliminationAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a lenient elimination audit code in its canonical LEA- form. */
    public static String normalizeLenientEliminationAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LEA-")) {
            return clean;
        }
        return String.format("LEA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lenient elimination audit score falls in. */
    public static String classifyLenientEliminationAudit(double score) {
        if (score < 12.0) {
            return "low";
        }
        if (score < 71.6) {
            return "high";
        }
        return "critical";
    }
}
