package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSubmissionCycleViews {
    private GlobalSubmissionCycleViews() {}

    public static GlobalSubmissionCycleView toGlobalSubmissionCycleView(GlobalSubmissionCycle item) {
        return new GlobalSubmissionCycleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getSource(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isActive()),
                Text.truncate(item.getCurrency(), 120),
                Integer.toString(item.getRevision()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSubmissionCycleView> toGlobalSubmissionCycleViews(List<GlobalSubmissionCycle> items) {
        List<GlobalSubmissionCycleView> views = new ArrayList<>();
        for (GlobalSubmissionCycle item : items) {
            views.add(toGlobalSubmissionCycleView(item));
        }
        return views;
    }

    public static double sumGlobalSubmissionCycleView(GlobalSubmissionCycleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedFloorValue + parsedMinimum + (double) parsedRevision;
    }
}
