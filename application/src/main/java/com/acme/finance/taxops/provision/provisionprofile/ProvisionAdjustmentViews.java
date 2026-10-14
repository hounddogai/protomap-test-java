package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionAdjustmentViews {
    private ProvisionAdjustmentViews() {}

    public static ProvisionAdjustmentView toProvisionAdjustmentView(ProvisionAdjustment item) {
        return new ProvisionAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getAttempts()),
                item.getPhone(),
                Integer.toString(item.getStartsAt()),
                item.getCostCenter(),
                Text.truncate(item.getContactEmail(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionAdjustmentView> toProvisionAdjustmentViews(List<ProvisionAdjustment> items) {
        List<ProvisionAdjustmentView> views = new ArrayList<>();
        for (ProvisionAdjustment item : items) {
            views.add(toProvisionAdjustmentView(item));
        }
        return views;
    }

    public static double sumProvisionAdjustmentView(ProvisionAdjustmentView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedBookingDate + (double) parsedAttempts + (double) parsedStartsAt;
    }
}
