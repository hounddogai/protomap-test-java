package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnAssignmentViews {
    private StatutoryReturnAssignmentViews() {}

    public static StatutoryReturnAssignmentView toStatutoryReturnAssignmentView(StatutoryReturnAssignment item) {
        return new StatutoryReturnAssignmentView(
                item.getCode(),
                item.getTitle(),
                item.getExternalRef(),
                String.valueOf(item.isVisible()),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnAssignmentView> toStatutoryReturnAssignmentViews(List<StatutoryReturnAssignment> items) {
        List<StatutoryReturnAssignmentView> views = new ArrayList<>();
        for (StatutoryReturnAssignment item : items) {
            views.add(toStatutoryReturnAssignmentView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnAssignmentView(StatutoryReturnAssignmentView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedMargin + (double) parsedUpdatedAt;
    }
}
