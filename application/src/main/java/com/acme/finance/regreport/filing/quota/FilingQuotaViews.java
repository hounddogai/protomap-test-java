package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingQuotaViews {
    private FilingQuotaViews() {}

    public static FilingQuotaView toFilingQuotaView(FilingQuota item) {
        return new FilingQuotaView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingQuotaView> toFilingQuotaViews(List<FilingQuota> items) {
        List<FilingQuotaView> views = new ArrayList<>();
        for (FilingQuota item : items) {
            views.add(toFilingQuotaView(item));
        }
        return views;
    }

    public static double sumFilingQuotaView(FilingQuotaView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedVersion + parsedThreshold + (double) parsedWindowDays;
    }
}
