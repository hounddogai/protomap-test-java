package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAllocationSnapshotPolicies {
    private CappedAllocationSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedAllocationSnapshot() {
        Policy policy = Retries.defaultPolicy("capped-allocation-snapshot");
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

    public static List<String> mergeCappedAllocationSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a capped allocation snapshot code in its canonical CAS- form. */
    public static String normalizeCappedAllocationSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CAS-")) {
            return clean;
        }
        return String.format("CAS-%s", clean.replace(" ", "-"));
    }
}
