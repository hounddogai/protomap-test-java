package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPaymentScheduleItemViews {
    private FallbackPaymentScheduleItemViews() {}

    public static FallbackPaymentScheduleItemView toFallbackPaymentScheduleItemView(FallbackPaymentScheduleItem item) {
        return new FallbackPaymentScheduleItemView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getCounterparty(),
                item.getCountry(),
                Text.truncate(item.getNotes(), 80),
                Text.truncate(item.getCostCenter(), 120),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPaymentScheduleItemView> toFallbackPaymentScheduleItemViews(List<FallbackPaymentScheduleItem> items) {
        List<FallbackPaymentScheduleItemView> views = new ArrayList<>();
        for (FallbackPaymentScheduleItem item : items) {
            views.add(toFallbackPaymentScheduleItemView(item));
        }
        return views;
    }

    public static double sumFallbackPaymentScheduleItemView(FallbackPaymentScheduleItemView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return parsedThreshold + (double) parsedEndsAt;
    }
}
