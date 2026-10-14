package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralReservationViews {
    private CollateralReservationViews() {}

    public static CollateralReservationView toCollateralReservationView(CollateralReservation item) {
        return new CollateralReservationView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getDescription(), 64),
                item.getExternalRef(),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralReservationView> toCollateralReservationViews(List<CollateralReservation> items) {
        List<CollateralReservationView> views = new ArrayList<>();
        for (CollateralReservation item : items) {
            views.add(toCollateralReservationView(item));
        }
        return views;
    }

    public static double sumCollateralReservationView(CollateralReservationView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedMaximum;
    }
}
