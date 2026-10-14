package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateEntryViews {
    private TemplateEntryViews() {}

    public static TemplateEntryView toTemplateEntryView(TemplateEntry item) {
        return new TemplateEntryView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getDurationMinutes()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateEntryView> toTemplateEntryViews(List<TemplateEntry> items) {
        List<TemplateEntryView> views = new ArrayList<>();
        for (TemplateEntry item : items) {
            views.add(toTemplateEntryView(item));
        }
        return views;
    }

    public static double sumTemplateEntryView(TemplateEntryView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedScore + (double) parsedDurationMinutes + parsedInterestRate;
    }
}
