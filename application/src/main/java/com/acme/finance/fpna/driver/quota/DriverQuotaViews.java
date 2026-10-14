package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverQuotaViews {
    private DriverQuotaViews() {}

    public static DriverQuotaView toDriverQuotaView(DriverQuota item) {
        return new DriverQuotaView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getSummary(), 64),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getUpdatedAt()),
                item.getSegment(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverQuotaView> toDriverQuotaViews(List<DriverQuota> items) {
        List<DriverQuotaView> views = new ArrayList<>();
        for (DriverQuota item : items) {
            views.add(toDriverQuotaView(item));
        }
        return views;
    }

    public static double sumDriverQuotaView(DriverQuotaView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedCapacity + (double) parsedUpdatedAt + (double) parsedStartsAt;
    }
}
