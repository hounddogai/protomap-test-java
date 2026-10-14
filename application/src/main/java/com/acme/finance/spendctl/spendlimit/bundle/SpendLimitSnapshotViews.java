package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitSnapshotViews {
    private SpendLimitSnapshotViews() {}

    public static SpendLimitSnapshotView toSpendLimitSnapshotView(SpendLimitSnapshot item) {
        return new SpendLimitSnapshotView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getCostCenter(),
                Integer.toString(item.getAttempts()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSegment(),
                item.getTimezone(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitSnapshotView> toSpendLimitSnapshotViews(List<SpendLimitSnapshot> items) {
        List<SpendLimitSnapshotView> views = new ArrayList<>();
        for (SpendLimitSnapshot item : items) {
            views.add(toSpendLimitSnapshotView(item));
        }
        return views;
    }

    public static double sumSpendLimitSnapshotView(SpendLimitSnapshotView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedCeiling + (double) parsedAttempts + parsedExposure;
    }
}
