package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalTierViews {
    private RenewalTierViews() {}

    public static RenewalTierView toRenewalTierView(RenewalTier item) {
        return new RenewalTierView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getFiscalPeriod(),
                Text.truncate(item.getGlAccount(), 40),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalTierView> toRenewalTierViews(List<RenewalTier> items) {
        List<RenewalTierView> views = new ArrayList<>();
        for (RenewalTier item : items) {
            views.add(toRenewalTierView(item));
        }
        return views;
    }

    public static double sumRenewalTierView(RenewalTierView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedRevision + (double) parsedUpdatedAt + parsedWeight;
    }
}
