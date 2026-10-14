package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalRenewalReservationViews {
    private GlobalRenewalReservationViews() {}

    public static GlobalRenewalReservationView toGlobalRenewalReservationView(GlobalRenewalReservation item) {
        return new GlobalRenewalReservationView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getCurrency(), 120),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalRenewalReservationView> toGlobalRenewalReservationViews(List<GlobalRenewalReservation> items) {
        List<GlobalRenewalReservationView> views = new ArrayList<>();
        for (GlobalRenewalReservation item : items) {
            views.add(toGlobalRenewalReservationView(item));
        }
        return views;
    }

    public static double sumGlobalRenewalReservationView(GlobalRenewalReservationView view) {
        double parsedRate = Double.parseDouble(view.rate());
        return parsedRate;
    }
}
