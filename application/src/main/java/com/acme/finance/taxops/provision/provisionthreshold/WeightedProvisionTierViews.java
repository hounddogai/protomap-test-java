package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedProvisionTierViews {
    private WeightedProvisionTierViews() {}

    public static WeightedProvisionTierView toWeightedProvisionTierView(WeightedProvisionTier item) {
        return new WeightedProvisionTierView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCategory(), 80),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getRevision()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedProvisionTierView> toWeightedProvisionTierViews(List<WeightedProvisionTier> items) {
        List<WeightedProvisionTierView> views = new ArrayList<>();
        for (WeightedProvisionTier item : items) {
            views.add(toWeightedProvisionTierView(item));
        }
        return views;
    }

    public static double sumWeightedProvisionTierView(WeightedProvisionTierView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedScore = Double.parseDouble(view.score());
        return parsedFxRate + parsedMargin + parsedScore;
    }
}
