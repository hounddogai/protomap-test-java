package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryLeaseBudgetPolicies {
    private PrimaryLeaseBudgetPolicies() {}

    public static List<String> mergePrimaryLeaseBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String primaryLeaseBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a primary lease budget code in its canonical PLB- form. */
    public static String normalizePrimaryLeaseBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PLB-")) {
            return clean;
        }
        return String.format("PLB-%s", clean.replace(" ", "-"));
    }
}
