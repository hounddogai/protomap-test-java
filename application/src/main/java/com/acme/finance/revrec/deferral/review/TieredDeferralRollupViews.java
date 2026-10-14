package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDeferralRollupViews {
    private TieredDeferralRollupViews() {}

    public static TieredDeferralRollupView toTieredDeferralRollupView(TieredDeferralRollup item) {
        return new TieredDeferralRollupView(
                item.getCode(),
                item.getName(),
                item.getEntityCode(),
                Integer.toString(item.getPriority()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getTitle(), 120),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDeferralRollupView> toTieredDeferralRollupViews(List<TieredDeferralRollup> items) {
        List<TieredDeferralRollupView> views = new ArrayList<>();
        for (TieredDeferralRollup item : items) {
            views.add(toTieredDeferralRollupView(item));
        }
        return views;
    }

    public static double sumTieredDeferralRollupView(TieredDeferralRollupView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedPriority + parsedMinimum + parsedRate;
    }
}
