package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionRollupViews {
    private DistributionRollupViews() {}

    public static DistributionRollupView toDistributionRollupView(DistributionRollup item) {
        return new DistributionRollupView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getSequence()),
                item.getSource(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionRollupView> toDistributionRollupViews(List<DistributionRollup> items) {
        List<DistributionRollupView> views = new ArrayList<>();
        for (DistributionRollup item : items) {
            views.add(toDistributionRollupView(item));
        }
        return views;
    }

    public static double sumDistributionRollupView(DistributionRollupView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedFxRate + (double) parsedSequence + (double) parsedBookingDate;
    }
}
