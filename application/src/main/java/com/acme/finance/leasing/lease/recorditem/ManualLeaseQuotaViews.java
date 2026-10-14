package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLeaseQuotaViews {
    private ManualLeaseQuotaViews() {}

    public static ManualLeaseQuotaView toManualLeaseQuotaView(ManualLeaseQuota item) {
        return new ManualLeaseQuotaView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                item.getCategory(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getCountry(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLeaseQuotaView> toManualLeaseQuotaViews(List<ManualLeaseQuota> items) {
        List<ManualLeaseQuotaView> views = new ArrayList<>();
        for (ManualLeaseQuota item : items) {
            views.add(toManualLeaseQuotaView(item));
        }
        return views;
    }

    public static double sumManualLeaseQuotaView(ManualLeaseQuotaView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedGraceDays + (double) parsedSequence + (double) parsedCreatedAt;
    }
}
