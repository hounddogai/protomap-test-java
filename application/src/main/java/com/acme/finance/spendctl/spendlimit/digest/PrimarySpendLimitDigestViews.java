package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimarySpendLimitDigestViews {
    private PrimarySpendLimitDigestViews() {}

    public static PrimarySpendLimitDigestView toPrimarySpendLimitDigestView(PrimarySpendLimitDigest item) {
        return new PrimarySpendLimitDigestView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getReviewer(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimarySpendLimitDigestView> toPrimarySpendLimitDigestViews(List<PrimarySpendLimitDigest> items) {
        List<PrimarySpendLimitDigestView> views = new ArrayList<>();
        for (PrimarySpendLimitDigest item : items) {
            views.add(toPrimarySpendLimitDigestView(item));
        }
        return views;
    }

    public static double sumPrimarySpendLimitDigestView(PrimarySpendLimitDigestView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedRate + (double) parsedLimit + parsedCeiling;
    }
}
