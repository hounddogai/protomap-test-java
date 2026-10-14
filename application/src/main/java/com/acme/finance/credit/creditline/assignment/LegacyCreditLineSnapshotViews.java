package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCreditLineSnapshotViews {
    private LegacyCreditLineSnapshotViews() {}

    public static LegacyCreditLineSnapshotView toLegacyCreditLineSnapshotView(LegacyCreditLineSnapshot item) {
        return new LegacyCreditLineSnapshotView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getUnit(),
                item.getTimezone(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCreditLineSnapshotView> toLegacyCreditLineSnapshotViews(List<LegacyCreditLineSnapshot> items) {
        List<LegacyCreditLineSnapshotView> views = new ArrayList<>();
        for (LegacyCreditLineSnapshot item : items) {
            views.add(toLegacyCreditLineSnapshotView(item));
        }
        return views;
    }

    public static double sumLegacyCreditLineSnapshotView(LegacyCreditLineSnapshotView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return parsedFloorValue + parsedInterestRate + (double) parsedAttempts;
    }
}
