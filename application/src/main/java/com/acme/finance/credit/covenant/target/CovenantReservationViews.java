package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantReservationViews {
    private CovenantReservationViews() {}

    public static CovenantReservationView toCovenantReservationView(CovenantReservation item) {
        return new CovenantReservationView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getLimit()),
                item.getLedgerCode(),
                item.getCategory(),
                Text.truncate(item.getTimezone(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantReservationView> toCovenantReservationViews(List<CovenantReservation> items) {
        List<CovenantReservationView> views = new ArrayList<>();
        for (CovenantReservation item : items) {
            views.add(toCovenantReservationView(item));
        }
        return views;
    }

    public static double sumCovenantReservationView(CovenantReservationView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedLimit;
    }
}
