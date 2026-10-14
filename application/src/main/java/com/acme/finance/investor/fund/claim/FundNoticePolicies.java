package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundNoticePolicies {
    private FundNoticePolicies() {}

    public static double fundNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeFundNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a fund notice score falls in. */
    public static String classifyFundNotice(double score) {
        if (score < 22.7) {
            return "minimal";
        }
        if (score < 93.5) {
            return "low";
        }
        return "watch";
    }

    /** Puts a fund notice code in its canonical FN- form. */
    public static String normalizeFundNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FN-")) {
            return clean;
        }
        return String.format("FN-%s", clean.replace(" ", "-"));
    }
}
