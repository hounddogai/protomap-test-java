package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPaymentScheduleEntryViews {
    private ManualPaymentScheduleEntryViews() {}

    public static ManualPaymentScheduleEntryView toManualPaymentScheduleEntryView(ManualPaymentScheduleEntry item) {
        return new ManualPaymentScheduleEntryView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getTenorDays()),
                item.getInvoiceRef(),
                item.getUnit(),
                Integer.toString(item.getUpdatedAt()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPaymentScheduleEntryView> toManualPaymentScheduleEntryViews(List<ManualPaymentScheduleEntry> items) {
        List<ManualPaymentScheduleEntryView> views = new ArrayList<>();
        for (ManualPaymentScheduleEntry item : items) {
            views.add(toManualPaymentScheduleEntryView(item));
        }
        return views;
    }

    public static double sumManualPaymentScheduleEntryView(ManualPaymentScheduleEntryView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedWindowDays + (double) parsedGraceDays + parsedPrincipal;
    }
}
