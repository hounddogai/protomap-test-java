package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalThresholdViews {
    private RenewalThresholdViews() {}

    public static RenewalThresholdView toRenewalThresholdView(RenewalThreshold item) {
        return new RenewalThresholdView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getSummary(),
                item.getUnit(),
                Text.truncate(item.getCategory(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalThresholdView> toRenewalThresholdViews(List<RenewalThreshold> items) {
        List<RenewalThresholdView> views = new ArrayList<>();
        for (RenewalThreshold item : items) {
            views.add(toRenewalThresholdView(item));
        }
        return views;
    }

    public static double sumRenewalThresholdView(RenewalThresholdView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedTaxRate + (double) parsedEndsAt + parsedRatio;
    }
}
