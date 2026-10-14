package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryTemplateNoticeViews {
    private PrimaryTemplateNoticeViews() {}

    public static PrimaryTemplateNoticeView toPrimaryTemplateNoticeView(PrimaryTemplateNotice item) {
        return new PrimaryTemplateNoticeView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getCountry(), 120),
                item.getCounterparty(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryTemplateNoticeView> toPrimaryTemplateNoticeViews(List<PrimaryTemplateNotice> items) {
        List<PrimaryTemplateNoticeView> views = new ArrayList<>();
        for (PrimaryTemplateNotice item : items) {
            views.add(toPrimaryTemplateNoticeView(item));
        }
        return views;
    }

    public static double sumPrimaryTemplateNoticeView(PrimaryTemplateNoticeView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedDurationMinutes;
    }
}
