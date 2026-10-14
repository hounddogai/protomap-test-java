package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotNoticePolicies {
    private TaxLotNoticePolicies() {}

    /** Names the band a tax lot notice score falls in. */
    public static String classifyTaxLotNotice(double score) {
        if (score < 4.5) {
            return "medium";
        }
        if (score < 7.0) {
            return "minimal";
        }
        if (score < 56.9) {
            return "critical";
        }
        return "watch";
    }

    /** Puts a tax lot notice code in its canonical TLN- form. */
    public static String normalizeTaxLotNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLN-")) {
            return clean;
        }
        return String.format("TLN-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTaxLotNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
