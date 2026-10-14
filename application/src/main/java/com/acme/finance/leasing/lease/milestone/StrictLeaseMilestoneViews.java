package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictLeaseMilestoneViews {
    private StrictLeaseMilestoneViews() {}

    public static StrictLeaseMilestoneView toStrictLeaseMilestoneView(StrictLeaseMilestone item) {
        return new StrictLeaseMilestoneView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getGlAccount(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictLeaseMilestoneView> toStrictLeaseMilestoneViews(List<StrictLeaseMilestone> items) {
        List<StrictLeaseMilestoneView> views = new ArrayList<>();
        for (StrictLeaseMilestone item : items) {
            views.add(toStrictLeaseMilestoneView(item));
        }
        return views;
    }

    public static double sumStrictLeaseMilestoneView(StrictLeaseMilestoneView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedEndsAt + parsedRatio + parsedFxRate;
    }
}
