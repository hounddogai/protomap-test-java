package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedScenarioNoticePolicies {
    private CappedScenarioNoticePolicies() {}

    public static List<String> mergeCappedScenarioNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a capped scenario notice code in its canonical CSN- form. */
    public static String normalizeCappedScenarioNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CSN-")) {
            return clean;
        }
        return String.format("CSN-%s", clean.replace(" ", "-"));
    }

    public static String cappedScenarioNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
