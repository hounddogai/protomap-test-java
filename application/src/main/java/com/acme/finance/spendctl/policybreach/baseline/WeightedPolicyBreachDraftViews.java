package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPolicyBreachDraftViews {
    private WeightedPolicyBreachDraftViews() {}

    public static WeightedPolicyBreachDraftView toWeightedPolicyBreachDraftView(WeightedPolicyBreachDraft item) {
        return new WeightedPolicyBreachDraftView(
                item.getCode(),
                item.getName(),
                item.getSummary(),
                item.getSegment(),
                item.getSource(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPolicyBreachDraftView> toWeightedPolicyBreachDraftViews(List<WeightedPolicyBreachDraft> items) {
        List<WeightedPolicyBreachDraftView> views = new ArrayList<>();
        for (WeightedPolicyBreachDraft item : items) {
            views.add(toWeightedPolicyBreachDraftView(item));
        }
        return views;
    }

    public static double sumWeightedPolicyBreachDraftView(WeightedPolicyBreachDraftView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return (double) parsedCreatedAt + parsedExposure + (double) parsedBookingDate;
    }
}
