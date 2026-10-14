package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseTierViews {
    private LeaseTierViews() {}

    public static LeaseTierView toLeaseTierView(LeaseTier item) {
        return new LeaseTierView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getRegion(), 120),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getEntityCode(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseTierView> toLeaseTierViews(List<LeaseTier> items) {
        List<LeaseTierView> views = new ArrayList<>();
        for (LeaseTier item : items) {
            views.add(toLeaseTierView(item));
        }
        return views;
    }

    public static double sumLeaseTierView(LeaseTierView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedExpiresAt + parsedInterestRate + parsedWeight;
    }
}
