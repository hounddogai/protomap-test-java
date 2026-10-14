package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientSweepAssignmentViews {
    private LenientSweepAssignmentViews() {}

    public static LenientSweepAssignmentView toLenientSweepAssignmentView(LenientSweepAssignment item) {
        return new LenientSweepAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientSweepAssignmentView> toLenientSweepAssignmentViews(List<LenientSweepAssignment> items) {
        List<LenientSweepAssignmentView> views = new ArrayList<>();
        for (LenientSweepAssignment item : items) {
            views.add(toLenientSweepAssignmentView(item));
        }
        return views;
    }

    public static double sumLenientSweepAssignmentView(LenientSweepAssignmentView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedAttempts + parsedMargin + parsedBudget;
    }
}
