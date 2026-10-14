package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPaymentScheduleScoreViews {
    private ScheduledPaymentScheduleScoreViews() {}

    public static ScheduledPaymentScheduleScoreView toScheduledPaymentScheduleScoreView(ScheduledPaymentScheduleScore item) {
        return new ScheduledPaymentScheduleScoreView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getCostCenter(),
                Text.truncate(item.getLocale(), 64),
                item.getOwnerId(),
                item.getCurrency(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getSequence()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPaymentScheduleScoreView> toScheduledPaymentScheduleScoreViews(List<ScheduledPaymentScheduleScore> items) {
        List<ScheduledPaymentScheduleScoreView> views = new ArrayList<>();
        for (ScheduledPaymentScheduleScore item : items) {
            views.add(toScheduledPaymentScheduleScoreView(item));
        }
        return views;
    }

    public static double sumScheduledPaymentScheduleScoreView(ScheduledPaymentScheduleScoreView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedInterestRate + (double) parsedSequence + parsedTaxRate;
    }
}
