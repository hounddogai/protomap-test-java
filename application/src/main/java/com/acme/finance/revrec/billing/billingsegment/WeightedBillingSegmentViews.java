package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedBillingSegmentViews {
    private WeightedBillingSegmentViews() {}

    public static WeightedBillingSegmentView toWeightedBillingSegmentView(WeightedBillingSegment item) {
        return new WeightedBillingSegmentView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getCountry(), 80),
                item.getCostCenter(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getExpiresAt()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedBillingSegmentView> toWeightedBillingSegmentViews(List<WeightedBillingSegment> items) {
        List<WeightedBillingSegmentView> views = new ArrayList<>();
        for (WeightedBillingSegment item : items) {
            views.add(toWeightedBillingSegmentView(item));
        }
        return views;
    }

    public static double sumWeightedBillingSegmentView(WeightedBillingSegmentView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedCreatedAt + (double) parsedBookingDate + parsedBudget;
    }
}
