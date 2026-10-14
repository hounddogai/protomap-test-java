package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementTemplateViews {
    private RemeasurementTemplateViews() {}

    public static RemeasurementTemplateView toRemeasurementTemplateView(RemeasurementTemplate item) {
        return new RemeasurementTemplateView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getFiscalPeriod(), 120),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementTemplateView> toRemeasurementTemplateViews(List<RemeasurementTemplate> items) {
        List<RemeasurementTemplateView> views = new ArrayList<>();
        for (RemeasurementTemplate item : items) {
            views.add(toRemeasurementTemplateView(item));
        }
        return views;
    }

    public static double sumRemeasurementTemplateView(RemeasurementTemplateView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedBookingDate + parsedInterestRate + (double) parsedBatchSize;
    }
}
