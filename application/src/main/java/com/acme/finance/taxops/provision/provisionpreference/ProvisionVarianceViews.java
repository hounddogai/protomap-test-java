package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionVarianceViews {
    private ProvisionVarianceViews() {}

    public static ProvisionVarianceView toProvisionVarianceView(ProvisionVariance item) {
        return new ProvisionVarianceView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getRegion(), 80),
                item.getLocale(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getNotes(), 80),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionVarianceView> toProvisionVarianceViews(List<ProvisionVariance> items) {
        List<ProvisionVarianceView> views = new ArrayList<>();
        for (ProvisionVariance item : items) {
            views.add(toProvisionVarianceView(item));
        }
        return views;
    }

    public static double sumProvisionVarianceView(ProvisionVarianceView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedBookingDate + parsedRatio + (double) parsedCapacity;
    }
}
