package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualRenewalSchedulePolicies {
    private ManualRenewalSchedulePolicies() {}

    public static int manualRenewalScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a manual renewal schedule code in its canonical MRS- form. */
    public static String normalizeManualRenewalScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MRS-")) {
            return clean;
        }
        return String.format("MRS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeManualRenewalScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 78008.0, in order. */
    public static int manualRenewalScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78008.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
