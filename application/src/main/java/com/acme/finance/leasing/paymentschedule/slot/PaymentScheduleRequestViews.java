package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleRequestViews {
    private PaymentScheduleRequestViews() {}

    public static PaymentScheduleRequestView toPaymentScheduleRequestView(PaymentScheduleRequest item) {
        return new PaymentScheduleRequestView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getDescription(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleRequestView> toPaymentScheduleRequestViews(List<PaymentScheduleRequest> items) {
        List<PaymentScheduleRequestView> views = new ArrayList<>();
        for (PaymentScheduleRequest item : items) {
            views.add(toPaymentScheduleRequestView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleRequestView(PaymentScheduleRequestView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedRevision + parsedCeiling + parsedTaxRate;
    }
}
