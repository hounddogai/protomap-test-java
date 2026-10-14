package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAttestationTargetViews {
    private GlobalAttestationTargetViews() {}

    public static GlobalAttestationTargetView toGlobalAttestationTargetView(GlobalAttestationTarget item) {
        return new GlobalAttestationTargetView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getContactEmail(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalAttestationTargetView> toGlobalAttestationTargetViews(List<GlobalAttestationTarget> items) {
        List<GlobalAttestationTargetView> views = new ArrayList<>();
        for (GlobalAttestationTarget item : items) {
            views.add(toGlobalAttestationTargetView(item));
        }
        return views;
    }

    public static double sumGlobalAttestationTargetView(GlobalAttestationTargetView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedBookingDate + parsedCost + (double) parsedGraceDays;
    }
}
