package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingExposureTargetViews {
    private PendingExposureTargetViews() {}

    public static PendingExposureTargetView toPendingExposureTargetView(PendingExposureTarget item) {
        return new PendingExposureTargetView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingExposureTargetView> toPendingExposureTargetViews(List<PendingExposureTarget> items) {
        List<PendingExposureTargetView> views = new ArrayList<>();
        for (PendingExposureTarget item : items) {
            views.add(toPendingExposureTargetView(item));
        }
        return views;
    }

    public static double sumPendingExposureTargetView(PendingExposureTargetView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedCreatedAt;
    }
}
