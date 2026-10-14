package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepQuotaViews {
    private SweepQuotaViews() {}

    public static SweepQuotaView toSweepQuotaView(SweepQuota item) {
        return new SweepQuotaView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getCountry(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepQuotaView> toSweepQuotaViews(List<SweepQuota> items) {
        List<SweepQuotaView> views = new ArrayList<>();
        for (SweepQuota item : items) {
            views.add(toSweepQuotaView(item));
        }
        return views;
    }

    public static double sumSweepQuotaView(SweepQuotaView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedQuantity + parsedCeiling + parsedFxRate;
    }
}
