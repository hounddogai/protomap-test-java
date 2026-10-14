package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundManifestViews {
    private FundManifestViews() {}

    public static FundManifestView toFundManifestView(FundManifest item) {
        return new FundManifestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getSegment(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundManifestView> toFundManifestViews(List<FundManifest> items) {
        List<FundManifestView> views = new ArrayList<>();
        for (FundManifest item : items) {
            views.add(toFundManifestView(item));
        }
        return views;
    }

    public static double sumFundManifestView(FundManifestView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedRetries;
    }
}
