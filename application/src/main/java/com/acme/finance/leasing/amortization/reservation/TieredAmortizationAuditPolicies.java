package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredAmortizationAuditPolicies {
    private TieredAmortizationAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredAmortizationAudit() {
        Policy policy = Retries.defaultPolicy("tiered-amortization-audit");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 53682.0, in order. */
    public static int tieredAmortizationAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53682.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeTieredAmortizationAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a tiered amortization audit code in its canonical TAA- form. */
    public static String normalizeTieredAmortizationAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TAA-")) {
            return clean;
        }
        return String.format("TAA-%s", clean.replace(" ", "-"));
    }
}
