package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPoolPolicyViews {
    private FallbackPoolPolicyViews() {}

    public static FallbackPoolPolicyView toFallbackPoolPolicyView(FallbackPoolPolicy item) {
        return new FallbackPoolPolicyView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPoolPolicyView> toFallbackPoolPolicyViews(List<FallbackPoolPolicy> items) {
        List<FallbackPoolPolicyView> views = new ArrayList<>();
        for (FallbackPoolPolicy item : items) {
            views.add(toFallbackPoolPolicyView(item));
        }
        return views;
    }

    public static double sumFallbackPoolPolicyView(FallbackPoolPolicyView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedRevision + parsedInterestRate + (double) parsedVersion;
    }
}
