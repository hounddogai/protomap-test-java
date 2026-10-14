package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredTaxLotReservationViews {
    private TieredTaxLotReservationViews() {}

    public static TieredTaxLotReservationView toTieredTaxLotReservationView(TieredTaxLotReservation item) {
        return new TieredTaxLotReservationView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredTaxLotReservationView> toTieredTaxLotReservationViews(List<TieredTaxLotReservation> items) {
        List<TieredTaxLotReservationView> views = new ArrayList<>();
        for (TieredTaxLotReservation item : items) {
            views.add(toTieredTaxLotReservationView(item));
        }
        return views;
    }

    public static double sumTieredTaxLotReservationView(TieredTaxLotReservationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedTaxRate + (double) parsedCapacity + parsedScore;
    }
}
