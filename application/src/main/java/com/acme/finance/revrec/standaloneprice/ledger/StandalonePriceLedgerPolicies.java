package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceLedgerPolicies {
    private StandalonePriceLedgerPolicies() {}

    /** Puts a standalone price ledger code in its canonical SPL- form. */
    public static String normalizeStandalonePriceLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPL-")) {
            return clean;
        }
        return String.format("SPL-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeStandalonePriceLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a standalone price ledger score falls in. */
    public static String classifyStandalonePriceLedger(double score) {
        if (score < 28.5) {
            return "medium";
        }
        if (score < 79.0) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceLedger() {
        Policy policy = Retries.defaultPolicy("standalone-price-ledger");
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
}
