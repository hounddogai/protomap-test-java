package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BankStatementBundlePolicies {
    private BankStatementBundlePolicies() {}

    public static String bankStatementBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a bank statement bundle code in its canonical BSB- form. */
    public static String normalizeBankStatementBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSB-")) {
            return clean;
        }
        return String.format("BSB-%s", clean.replace(" ", "-"));
    }

    public static int bankStatementBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
