package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRatingMilestonePolicies {
    private CappedRatingMilestonePolicies() {}

    public static String cappedRatingMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a capped rating milestone code in its canonical CRM- form. */
    public static String normalizeCappedRatingMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CRM-")) {
            return clean;
        }
        return String.format("CRM-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeCappedRatingMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
