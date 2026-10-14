package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleWindowViews {
    private PaymentScheduleWindowViews() {}

    public static PaymentScheduleWindowView toPaymentScheduleWindowView(PaymentScheduleWindow item) {
        return new PaymentScheduleWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleWindowView> toPaymentScheduleWindowViews(List<PaymentScheduleWindow> items) {
        List<PaymentScheduleWindowView> views = new ArrayList<>();
        for (PaymentScheduleWindow item : items) {
            views.add(toPaymentScheduleWindowView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleWindowView(PaymentScheduleWindowView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedMinimum + (double) parsedCreatedAt;
    }
}
