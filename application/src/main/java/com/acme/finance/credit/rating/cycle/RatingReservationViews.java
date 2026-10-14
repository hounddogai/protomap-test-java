package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingReservationViews {
    private RatingReservationViews() {}

    public static RatingReservationView toRatingReservationView(RatingReservation item) {
        return new RatingReservationView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCountry(), 64),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getExternalRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingReservationView> toRatingReservationViews(List<RatingReservation> items) {
        List<RatingReservationView> views = new ArrayList<>();
        for (RatingReservation item : items) {
            views.add(toRatingReservationView(item));
        }
        return views;
    }

    public static double sumRatingReservationView(RatingReservationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedTaxRate + parsedWeight;
    }
}
