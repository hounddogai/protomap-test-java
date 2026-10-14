package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionOverrideViews {
    private ProvisionOverrideViews() {}

    public static ProvisionOverrideView toProvisionOverrideView(ProvisionOverride item) {
        return new ProvisionOverrideView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionOverrideView> toProvisionOverrideViews(List<ProvisionOverride> items) {
        List<ProvisionOverrideView> views = new ArrayList<>();
        for (ProvisionOverride item : items) {
            views.add(toProvisionOverrideView(item));
        }
        return views;
    }

    public static double sumProvisionOverrideView(ProvisionOverrideView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedBookingDate + (double) parsedStartsAt + parsedCeiling;
    }
}
