package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingExposureRollupViews {
    private PendingExposureRollupViews() {}

    public static PendingExposureRollupView toPendingExposureRollupView(PendingExposureRollup item) {
        return new PendingExposureRollupView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getContactEmail(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getGlAccount(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingExposureRollupView> toPendingExposureRollupViews(List<PendingExposureRollup> items) {
        List<PendingExposureRollupView> views = new ArrayList<>();
        for (PendingExposureRollup item : items) {
            views.add(toPendingExposureRollupView(item));
        }
        return views;
    }

    public static double sumPendingExposureRollupView(PendingExposureRollupView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedScore = Double.parseDouble(view.score());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedGraceDays + parsedScore + parsedRatio;
    }
}
