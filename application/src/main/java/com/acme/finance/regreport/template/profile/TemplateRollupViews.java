package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateRollupViews {
    private TemplateRollupViews() {}

    public static TemplateRollupView toTemplateRollupView(TemplateRollup item) {
        return new TemplateRollupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getLedgerCode(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getGraceDays()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getNotes(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateRollupView> toTemplateRollupViews(List<TemplateRollup> items) {
        List<TemplateRollupView> views = new ArrayList<>();
        for (TemplateRollup item : items) {
            views.add(toTemplateRollupView(item));
        }
        return views;
    }

    public static double sumTemplateRollupView(TemplateRollupView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedCapacity + (double) parsedBookingDate + (double) parsedGraceDays;
    }
}
