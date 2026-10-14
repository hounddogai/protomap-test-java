package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientTemplateScheduleViews {
    private LenientTemplateScheduleViews() {}

    public static LenientTemplateScheduleView toLenientTemplateScheduleView(LenientTemplateSchedule item) {
        return new LenientTemplateScheduleView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientTemplateScheduleView> toLenientTemplateScheduleViews(List<LenientTemplateSchedule> items) {
        List<LenientTemplateScheduleView> views = new ArrayList<>();
        for (LenientTemplateSchedule item : items) {
            views.add(toLenientTemplateScheduleView(item));
        }
        return views;
    }

    public static double sumLenientTemplateScheduleView(LenientTemplateScheduleView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedTenorDays;
    }
}
