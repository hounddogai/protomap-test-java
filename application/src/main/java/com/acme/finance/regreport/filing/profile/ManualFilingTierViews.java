package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualFilingTierViews {
    private ManualFilingTierViews() {}

    public static ManualFilingTierView toManualFilingTierView(ManualFilingTier item) {
        return new ManualFilingTierView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getQuantity()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualFilingTierView> toManualFilingTierViews(List<ManualFilingTier> items) {
        List<ManualFilingTierView> views = new ArrayList<>();
        for (ManualFilingTier item : items) {
            views.add(toManualFilingTierView(item));
        }
        return views;
    }

    public static double sumManualFilingTierView(ManualFilingTierView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedThreshold + (double) parsedBookingDate + (double) parsedQuantity;
    }
}
