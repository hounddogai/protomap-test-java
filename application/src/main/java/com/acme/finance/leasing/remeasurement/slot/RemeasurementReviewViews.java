package com.acme.finance.leasing.remeasurement.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementReviewViews {
    private RemeasurementReviewViews() {}

    public static RemeasurementReviewView toRemeasurementReviewView(RemeasurementReview item) {
        return new RemeasurementReviewView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getEndsAt()),
                item.getLedgerCode(),
                Integer.toString(item.getCapacity()),
                item.getDescription(),
                item.getUnit(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementReviewView> toRemeasurementReviewViews(List<RemeasurementReview> items) {
        List<RemeasurementReviewView> views = new ArrayList<>();
        for (RemeasurementReview item : items) {
            views.add(toRemeasurementReviewView(item));
        }
        return views;
    }

    public static double sumRemeasurementReviewView(RemeasurementReviewView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedTenorDays + (double) parsedEndsAt + (double) parsedCapacity;
    }
}
