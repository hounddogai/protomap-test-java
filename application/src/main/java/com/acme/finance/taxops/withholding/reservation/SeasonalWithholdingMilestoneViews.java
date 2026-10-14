package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalWithholdingMilestoneViews {
    private SeasonalWithholdingMilestoneViews() {}

    public static SeasonalWithholdingMilestoneView toSeasonalWithholdingMilestoneView(SeasonalWithholdingMilestone item) {
        return new SeasonalWithholdingMilestoneView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getStartsAt()),
                item.getCounterparty(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalWithholdingMilestoneView> toSeasonalWithholdingMilestoneViews(List<SeasonalWithholdingMilestone> items) {
        List<SeasonalWithholdingMilestoneView> views = new ArrayList<>();
        for (SeasonalWithholdingMilestone item : items) {
            views.add(toSeasonalWithholdingMilestoneView(item));
        }
        return views;
    }

    public static double sumSeasonalWithholdingMilestoneView(SeasonalWithholdingMilestoneView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedStartsAt + (double) parsedPriority + (double) parsedAttempts;
    }
}
