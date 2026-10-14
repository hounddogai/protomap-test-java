package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingReservationViews {
    private FilingReservationViews() {}

    public static FilingReservationView toFilingReservationView(FilingReservation item) {
        return new FilingReservationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getCostCenter(), 40),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getEntityCode(),
                Integer.toString(item.getTenorDays()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingReservationView> toFilingReservationViews(List<FilingReservation> items) {
        List<FilingReservationView> views = new ArrayList<>();
        for (FilingReservation item : items) {
            views.add(toFilingReservationView(item));
        }
        return views;
    }

    public static double sumFilingReservationView(FilingReservationView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedBatchSize + parsedFxRate + (double) parsedTenorDays;
    }
}
