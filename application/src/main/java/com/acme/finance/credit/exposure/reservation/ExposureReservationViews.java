package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureReservationViews {
    private ExposureReservationViews() {}

    public static ExposureReservationView toExposureReservationView(ExposureReservation item) {
        return new ExposureReservationView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getCostCenter(), 120),
                Text.truncate(item.getSegment(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureReservationView> toExposureReservationViews(List<ExposureReservation> items) {
        List<ExposureReservationView> views = new ArrayList<>();
        for (ExposureReservation item : items) {
            views.add(toExposureReservationView(item));
        }
        return views;
    }

    public static double sumExposureReservationView(ExposureReservationView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedMinimum;
    }
}
