package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingPlanViews {
    private FilingPlanViews() {}

    public static FilingPlanView toFilingPlanView(FilingPlan item) {
        return new FilingPlanView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getRegion(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingPlanView> toFilingPlanViews(List<FilingPlan> items) {
        List<FilingPlanView> views = new ArrayList<>();
        for (FilingPlan item : items) {
            views.add(toFilingPlanView(item));
        }
        return views;
    }

    public static double sumFilingPlanView(FilingPlanView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedScore + (double) parsedRevision + parsedFloorValue;
    }
}
