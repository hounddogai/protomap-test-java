package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralTemplateViews {
    private DeferralTemplateViews() {}

    public static DeferralTemplateView toDeferralTemplateView(DeferralTemplate item) {
        return new DeferralTemplateView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getChannel(),
                item.getUnit(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getSegment(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralTemplateView> toDeferralTemplateViews(List<DeferralTemplate> items) {
        List<DeferralTemplateView> views = new ArrayList<>();
        for (DeferralTemplate item : items) {
            views.add(toDeferralTemplateView(item));
        }
        return views;
    }

    public static double sumDeferralTemplateView(DeferralTemplateView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedBookingDate + parsedMinimum + parsedWeight;
    }
}
