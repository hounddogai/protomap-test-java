package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalEliminationLedgerPolicies {
    private SeasonalEliminationLedgerPolicies() {}

    public static List<String> mergeSeasonalEliminationLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalEliminationLedger() {
        Policy policy = Retries.defaultPolicy("seasonal-elimination-ledger");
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

    /** Puts a seasonal elimination ledger code in its canonical SEL- form. */
    public static String normalizeSeasonalEliminationLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SEL-")) {
            return clean;
        }
        return String.format("SEL-%s", clean.replace(" ", "-"));
    }

    public static int seasonalEliminationLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
