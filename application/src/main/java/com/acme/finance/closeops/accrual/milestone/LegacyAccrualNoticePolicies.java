package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAccrualNoticePolicies {
    private LegacyAccrualNoticePolicies() {}

    /** Puts a legacy accrual notice code in its canonical LAN- form. */
    public static String normalizeLegacyAccrualNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAN-")) {
            return clean;
        }
        return String.format("LAN-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeLegacyAccrualNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
