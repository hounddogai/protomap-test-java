package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanEstimateViews {
    private HeadcountPlanEstimateViews() {}

    public static HeadcountPlanEstimateView toHeadcountPlanEstimateView(HeadcountPlanEstimate item) {
        return new HeadcountPlanEstimateView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                item.getEntityCode(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getChannel(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanEstimateView> toHeadcountPlanEstimateViews(List<HeadcountPlanEstimate> items) {
        List<HeadcountPlanEstimateView> views = new ArrayList<>();
        for (HeadcountPlanEstimate item : items) {
            views.add(toHeadcountPlanEstimateView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanEstimateView(HeadcountPlanEstimateView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedGraceDays + (double) parsedBookingDate + parsedCeiling;
    }
}
