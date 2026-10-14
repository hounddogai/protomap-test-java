package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementDigestViews {
    private RemeasurementDigestViews() {}

    public static RemeasurementDigestView toRemeasurementDigestView(RemeasurementDigest item) {
        return new RemeasurementDigestView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getInvoiceRef(),
                item.getReviewer(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementDigestView> toRemeasurementDigestViews(List<RemeasurementDigest> items) {
        List<RemeasurementDigestView> views = new ArrayList<>();
        for (RemeasurementDigest item : items) {
            views.add(toRemeasurementDigestView(item));
        }
        return views;
    }

    public static double sumRemeasurementDigestView(RemeasurementDigestView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedUpdatedAt + (double) parsedStartsAt;
    }
}
