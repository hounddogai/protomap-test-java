package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedFundReservationViews {
    private WeightedFundReservationViews() {}

    public static WeightedFundReservationView toWeightedFundReservationView(WeightedFundReservation item) {
        return new WeightedFundReservationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedFundReservationView> toWeightedFundReservationViews(List<WeightedFundReservation> items) {
        List<WeightedFundReservationView> views = new ArrayList<>();
        for (WeightedFundReservation item : items) {
            views.add(toWeightedFundReservationView(item));
        }
        return views;
    }

    public static double sumWeightedFundReservationView(WeightedFundReservationView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedCost + parsedMargin;
    }
}
