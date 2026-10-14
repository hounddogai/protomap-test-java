package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackDeferralBundleViews {
    private FallbackDeferralBundleViews() {}

    public static FallbackDeferralBundleView toFallbackDeferralBundleView(FallbackDeferralBundle item) {
        return new FallbackDeferralBundleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getChannel(), 120),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackDeferralBundleView> toFallbackDeferralBundleViews(List<FallbackDeferralBundle> items) {
        List<FallbackDeferralBundleView> views = new ArrayList<>();
        for (FallbackDeferralBundle item : items) {
            views.add(toFallbackDeferralBundleView(item));
        }
        return views;
    }

    public static double sumFallbackDeferralBundleView(FallbackDeferralBundleView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedDurationMinutes + parsedTaxRate + (double) parsedEndsAt;
    }
}
