package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledScenarioTemplateViews {
    private ScheduledScenarioTemplateViews() {}

    public static ScheduledScenarioTemplateView toScheduledScenarioTemplateView(ScheduledScenarioTemplate item) {
        return new ScheduledScenarioTemplateView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getWindowDays()),
                item.getCategory(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getLimit()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledScenarioTemplateView> toScheduledScenarioTemplateViews(List<ScheduledScenarioTemplate> items) {
        List<ScheduledScenarioTemplateView> views = new ArrayList<>();
        for (ScheduledScenarioTemplate item : items) {
            views.add(toScheduledScenarioTemplateView(item));
        }
        return views;
    }

    public static double sumScheduledScenarioTemplateView(ScheduledScenarioTemplateView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedScore + parsedRatio + (double) parsedWindowDays;
    }
}
