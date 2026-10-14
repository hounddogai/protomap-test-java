package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveScenarioScheduleViews {
    private AdaptiveScenarioScheduleViews() {}

    public static AdaptiveScenarioScheduleView toAdaptiveScenarioScheduleView(AdaptiveScenarioSchedule item) {
        return new AdaptiveScenarioScheduleView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getGlAccount(), 120),
                item.getContactEmail(),
                Text.truncate(item.getCountry(), 120),
                item.getSource(),
                Text.truncate(item.getLocale(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveScenarioScheduleView> toAdaptiveScenarioScheduleViews(List<AdaptiveScenarioSchedule> items) {
        List<AdaptiveScenarioScheduleView> views = new ArrayList<>();
        for (AdaptiveScenarioSchedule item : items) {
            views.add(toAdaptiveScenarioScheduleView(item));
        }
        return views;
    }

    public static double sumAdaptiveScenarioScheduleView(AdaptiveScenarioScheduleView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedFxRate;
    }
}
