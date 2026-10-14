package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedScheduleQuotaViews {
    private CappedScheduleQuotaViews() {}

    public static CappedScheduleQuotaView toCappedScheduleQuotaView(CappedScheduleQuota item) {
        return new CappedScheduleQuotaView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedScheduleQuotaView> toCappedScheduleQuotaViews(List<CappedScheduleQuota> items) {
        List<CappedScheduleQuotaView> views = new ArrayList<>();
        for (CappedScheduleQuota item : items) {
            views.add(toCappedScheduleQuotaView(item));
        }
        return views;
    }

    public static double sumCappedScheduleQuotaView(CappedScheduleQuotaView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedPrincipal + (double) parsedCreatedAt + parsedThreshold;
    }
}
