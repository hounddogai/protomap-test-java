package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveReconciliationReservationViews {
    private AdaptiveReconciliationReservationViews() {}

    public static AdaptiveReconciliationReservationView toAdaptiveReconciliationReservationView(AdaptiveReconciliationReservation item) {
        return new AdaptiveReconciliationReservationView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getBatchSize()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveReconciliationReservationView> toAdaptiveReconciliationReservationViews(List<AdaptiveReconciliationReservation> items) {
        List<AdaptiveReconciliationReservationView> views = new ArrayList<>();
        for (AdaptiveReconciliationReservation item : items) {
            views.add(toAdaptiveReconciliationReservationView(item));
        }
        return views;
    }

    public static double sumAdaptiveReconciliationReservationView(AdaptiveReconciliationReservationView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedVersion + parsedWeight + (double) parsedBatchSize;
    }
}
