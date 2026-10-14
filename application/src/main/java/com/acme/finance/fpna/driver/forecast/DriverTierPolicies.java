package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverTierPolicies {
    private DriverTierPolicies() {}

    public static List<String> mergeDriverTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a driver tier code in its canonical DT- form. */
    public static String normalizeDriverTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DT-")) {
            return clean;
        }
        return String.format("DT-%s", clean.replace(" ", "-"));
    }
}
