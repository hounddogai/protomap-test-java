package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptivePeriodCloseScoreViews {
    private AdaptivePeriodCloseScoreViews() {}

    public static AdaptivePeriodCloseScoreView toAdaptivePeriodCloseScoreView(AdaptivePeriodCloseScore item) {
        return new AdaptivePeriodCloseScoreView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getRevision()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptivePeriodCloseScoreView> toAdaptivePeriodCloseScoreViews(List<AdaptivePeriodCloseScore> items) {
        List<AdaptivePeriodCloseScoreView> views = new ArrayList<>();
        for (AdaptivePeriodCloseScore item : items) {
            views.add(toAdaptivePeriodCloseScoreView(item));
        }
        return views;
    }

    public static double sumAdaptivePeriodCloseScoreView(AdaptivePeriodCloseScoreView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedRatio + (double) parsedRevision;
    }
}
