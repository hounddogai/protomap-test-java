package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTemplateAdjustmentViews {
    private DefaultTemplateAdjustmentViews() {}

    public static DefaultTemplateAdjustmentView toDefaultTemplateAdjustmentView(DefaultTemplateAdjustment item) {
        return new DefaultTemplateAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getContactEmail(), 80),
                item.getCostCenter(),
                item.getCountry(),
                Integer.toString(item.getStartsAt()),
                item.getLocale(),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getRegion(), 120),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultTemplateAdjustmentView> toDefaultTemplateAdjustmentViews(List<DefaultTemplateAdjustment> items) {
        List<DefaultTemplateAdjustmentView> views = new ArrayList<>();
        for (DefaultTemplateAdjustment item : items) {
            views.add(toDefaultTemplateAdjustmentView(item));
        }
        return views;
    }

    public static double sumDefaultTemplateAdjustmentView(DefaultTemplateAdjustmentView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedStartsAt + (double) parsedWindowDays + (double) parsedGraceDays;
    }
}
