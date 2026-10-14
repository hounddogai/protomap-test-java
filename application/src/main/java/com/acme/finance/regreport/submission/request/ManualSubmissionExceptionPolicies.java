package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualSubmissionExceptionPolicies {
    private ManualSubmissionExceptionPolicies() {}

    public static double manualSubmissionExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a manual submission exception code in its canonical MSE- form. */
    public static String normalizeManualSubmissionExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MSE-")) {
            return clean;
        }
        return String.format("MSE-%s", clean.replace(" ", "-"));
    }
}
