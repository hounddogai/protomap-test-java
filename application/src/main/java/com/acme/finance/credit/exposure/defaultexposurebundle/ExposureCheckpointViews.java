package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureCheckpointViews {
    private ExposureCheckpointViews() {}

    public static ExposureCheckpointView toExposureCheckpointView(ExposureCheckpoint item) {
        return new ExposureCheckpointView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getRegion(), 40),
                Integer.toString(item.getValueDate()),
                item.getCountry(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureCheckpointView> toExposureCheckpointViews(List<ExposureCheckpoint> items) {
        List<ExposureCheckpointView> views = new ArrayList<>();
        for (ExposureCheckpoint item : items) {
            views.add(toExposureCheckpointView(item));
        }
        return views;
    }

    public static double sumExposureCheckpointView(ExposureCheckpointView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedValueDate + (double) parsedCreatedAt + (double) parsedBookingDate;
    }
}
