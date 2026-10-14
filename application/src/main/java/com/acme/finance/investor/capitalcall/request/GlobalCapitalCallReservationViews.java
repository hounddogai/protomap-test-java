package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCapitalCallReservationViews {
    private GlobalCapitalCallReservationViews() {}

    public static GlobalCapitalCallReservationView toGlobalCapitalCallReservationView(GlobalCapitalCallReservation item) {
        return new GlobalCapitalCallReservationView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getLocale(), 80),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCapitalCallReservationView> toGlobalCapitalCallReservationViews(List<GlobalCapitalCallReservation> items) {
        List<GlobalCapitalCallReservationView> views = new ArrayList<>();
        for (GlobalCapitalCallReservation item : items) {
            views.add(toGlobalCapitalCallReservationView(item));
        }
        return views;
    }

    public static double sumGlobalCapitalCallReservationView(GlobalCapitalCallReservationView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedCost + (double) parsedPriority;
    }
}
