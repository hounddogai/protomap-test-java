package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultHeadcountPlanAssignmentViews {
    private DefaultHeadcountPlanAssignmentViews() {}

    public static DefaultHeadcountPlanAssignmentView toDefaultHeadcountPlanAssignmentView(DefaultHeadcountPlanAssignment item) {
        return new DefaultHeadcountPlanAssignmentView(
                item.getCode(),
                item.getTitle(),
                item.getSegment(),
                item.getUnit(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultHeadcountPlanAssignmentView> toDefaultHeadcountPlanAssignmentViews(List<DefaultHeadcountPlanAssignment> items) {
        List<DefaultHeadcountPlanAssignmentView> views = new ArrayList<>();
        for (DefaultHeadcountPlanAssignment item : items) {
            views.add(toDefaultHeadcountPlanAssignmentView(item));
        }
        return views;
    }

    public static double sumDefaultHeadcountPlanAssignmentView(DefaultHeadcountPlanAssignmentView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedFxRate + parsedScore + (double) parsedWindowDays;
    }
}
