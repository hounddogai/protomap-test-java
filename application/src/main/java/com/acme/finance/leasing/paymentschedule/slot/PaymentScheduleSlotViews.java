package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleSlotViews {
    private PaymentScheduleSlotViews() {}

    public static PaymentScheduleSlotView toPaymentScheduleSlotView(PaymentScheduleSlot item) {
        return new PaymentScheduleSlotView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getOwnerId(), 40),
                Integer.toString(item.getTenorDays()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleSlotView> toPaymentScheduleSlotViews(List<PaymentScheduleSlot> items) {
        List<PaymentScheduleSlotView> views = new ArrayList<>();
        for (PaymentScheduleSlot item : items) {
            views.add(toPaymentScheduleSlotView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleSlotView(PaymentScheduleSlotView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedTaxRate + parsedRatio + (double) parsedTenorDays;
    }
}
