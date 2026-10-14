package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentSchedulePreferenceViews {
    private PaymentSchedulePreferenceViews() {}

    public static PaymentSchedulePreferenceView toPaymentSchedulePreferenceView(PaymentSchedulePreference item) {
        return new PaymentSchedulePreferenceView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Text.truncate(item.getRegion(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getLocale(),
                Text.truncate(item.getLedgerCode(), 64),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentSchedulePreferenceView> toPaymentSchedulePreferenceViews(List<PaymentSchedulePreference> items) {
        List<PaymentSchedulePreferenceView> views = new ArrayList<>();
        for (PaymentSchedulePreference item : items) {
            views.add(toPaymentSchedulePreferenceView(item));
        }
        return views;
    }

    public static double sumPaymentSchedulePreferenceView(PaymentSchedulePreferenceView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return parsedWeight + (double) parsedQuantity + (double) parsedRevision;
    }
}
