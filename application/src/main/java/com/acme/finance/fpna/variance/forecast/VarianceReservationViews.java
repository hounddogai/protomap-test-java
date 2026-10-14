package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceReservationViews {
    private VarianceReservationViews() {}

    public static VarianceReservationView toVarianceReservationView(VarianceReservation item) {
        return new VarianceReservationView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getCountry(), 120),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceReservationView> toVarianceReservationViews(List<VarianceReservation> items) {
        List<VarianceReservationView> views = new ArrayList<>();
        for (VarianceReservation item : items) {
            views.add(toVarianceReservationView(item));
        }
        return views;
    }

    public static double sumVarianceReservationView(VarianceReservationView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
