package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveVarianceProfileViews {
    private AdaptiveVarianceProfileViews() {}

    public static AdaptiveVarianceProfileView toAdaptiveVarianceProfileView(AdaptiveVarianceProfile item) {
        return new AdaptiveVarianceProfileView(
                item.getCode(),
                item.getName(),
                item.getEntityCode(),
                item.getTimezone(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveVarianceProfileView> toAdaptiveVarianceProfileViews(List<AdaptiveVarianceProfile> items) {
        List<AdaptiveVarianceProfileView> views = new ArrayList<>();
        for (AdaptiveVarianceProfile item : items) {
            views.add(toAdaptiveVarianceProfileView(item));
        }
        return views;
    }

    public static double sumAdaptiveVarianceProfileView(AdaptiveVarianceProfileView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedMinimum;
    }
}
