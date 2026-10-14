package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackNexusLedgerPolicies {
    private FallbackNexusLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackNexusLedger() {
        Policy policy = Retries.defaultPolicy("fallback-nexus-ledger");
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

    public static double fallbackNexusLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeFallbackNexusLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a fallback nexus ledger code in its canonical FNL- form. */
    public static String normalizeFallbackNexusLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FNL-")) {
            return clean;
        }
        return String.format("FNL-%s", clean.replace(" ", "-"));
    }
}
