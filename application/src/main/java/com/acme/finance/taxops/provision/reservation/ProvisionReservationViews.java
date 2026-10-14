package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionReservationViews {
    private ProvisionReservationViews() {}

    public static ProvisionReservationView toProvisionReservationView(ProvisionReservation item) {
        return new ProvisionReservationView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getPhone(),
                item.getNotes(),
                item.getCostCenter(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionReservationView> toProvisionReservationViews(List<ProvisionReservation> items) {
        List<ProvisionReservationView> views = new ArrayList<>();
        for (ProvisionReservation item : items) {
            views.add(toProvisionReservationView(item));
        }
        return views;
    }

    public static double sumProvisionReservationView(ProvisionReservationView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedWindowDays + parsedBudget + (double) parsedLimit;
    }
}
