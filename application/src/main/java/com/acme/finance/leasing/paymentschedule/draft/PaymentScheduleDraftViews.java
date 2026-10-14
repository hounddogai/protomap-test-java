package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleDraftViews {
    private PaymentScheduleDraftViews() {}

    public static PaymentScheduleDraftView toPaymentScheduleDraftView(PaymentScheduleDraft item) {
        return new PaymentScheduleDraftView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getLedgerCode(),
                item.getContactEmail(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleDraftView> toPaymentScheduleDraftViews(List<PaymentScheduleDraft> items) {
        List<PaymentScheduleDraftView> views = new ArrayList<>();
        for (PaymentScheduleDraft item : items) {
            views.add(toPaymentScheduleDraftView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleDraftView(PaymentScheduleDraftView view) {
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedVersion;
    }
}
