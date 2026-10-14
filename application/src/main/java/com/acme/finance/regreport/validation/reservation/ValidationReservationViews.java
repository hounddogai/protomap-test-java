package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationReservationViews {
    private ValidationReservationViews() {}

    public static ValidationReservationView toValidationReservationView(ValidationReservation item) {
        return new ValidationReservationView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getCountry(),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationReservationView> toValidationReservationViews(List<ValidationReservation> items) {
        List<ValidationReservationView> views = new ArrayList<>();
        for (ValidationReservation item : items) {
            views.add(toValidationReservationView(item));
        }
        return views;
    }

    public static double sumValidationReservationView(ValidationReservationView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedFloorValue + (double) parsedBatchSize + parsedThreshold;
    }
}
