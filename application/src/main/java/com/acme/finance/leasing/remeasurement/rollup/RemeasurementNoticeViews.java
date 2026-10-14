package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementNoticeViews {
    private RemeasurementNoticeViews() {}

    public static RemeasurementNoticeView toRemeasurementNoticeView(RemeasurementNotice item) {
        return new RemeasurementNoticeView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getChannel(), 40),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementNoticeView> toRemeasurementNoticeViews(List<RemeasurementNotice> items) {
        List<RemeasurementNoticeView> views = new ArrayList<>();
        for (RemeasurementNotice item : items) {
            views.add(toRemeasurementNoticeView(item));
        }
        return views;
    }

    public static double sumRemeasurementNoticeView(RemeasurementNoticeView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedScore = Double.parseDouble(view.score());
        return parsedFloorValue + (double) parsedExpiresAt + parsedScore;
    }
}
