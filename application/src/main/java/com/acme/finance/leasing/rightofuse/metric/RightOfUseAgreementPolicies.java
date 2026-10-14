package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseAgreementPolicies {
    private RightOfUseAgreementPolicies() {}

    /** Puts a right of use agreement code in its canonical ROUA- form. */
    public static String normalizeRightOfUseAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUA-")) {
            return clean;
        }
        return String.format("ROUA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRightOfUseAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 9095.0, in order. */
    public static int rightOfUseAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9095.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String rightOfUseAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
