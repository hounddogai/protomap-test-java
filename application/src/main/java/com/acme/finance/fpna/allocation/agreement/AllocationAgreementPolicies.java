package com.acme.finance.fpna.allocation.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationAgreementPolicies {
    private AllocationAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationAgreement() {
        Policy policy = Retries.defaultPolicy("allocation-agreement");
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

    /** Puts a allocation agreement code in its canonical AA- form. */
    public static String normalizeAllocationAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AA-")) {
            return clean;
        }
        return String.format("AA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeAllocationAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
