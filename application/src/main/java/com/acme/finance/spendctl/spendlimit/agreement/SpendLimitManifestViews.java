package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitManifestViews {
    private SpendLimitManifestViews() {}

    public static SpendLimitManifestView toSpendLimitManifestView(SpendLimitManifest item) {
        return new SpendLimitManifestView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getCountry(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitManifestView> toSpendLimitManifestViews(List<SpendLimitManifest> items) {
        List<SpendLimitManifestView> views = new ArrayList<>();
        for (SpendLimitManifest item : items) {
            views.add(toSpendLimitManifestView(item));
        }
        return views;
    }

    public static double sumSpendLimitManifestView(SpendLimitManifestView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedRetries + parsedMargin + parsedCeiling;
    }
}
