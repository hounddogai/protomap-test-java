package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalProfileViews {
    private RenewalProfileViews() {}

    public static RenewalProfileView toRenewalProfileView(RenewalProfile item) {
        return new RenewalProfileView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getCostCenter(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalProfileView> toRenewalProfileViews(List<RenewalProfile> items) {
        List<RenewalProfileView> views = new ArrayList<>();
        for (RenewalProfile item : items) {
            views.add(toRenewalProfileView(item));
        }
        return views;
    }

    public static double sumRenewalProfileView(RenewalProfileView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedBudget + parsedFxRate + parsedDiscount;
    }
}
