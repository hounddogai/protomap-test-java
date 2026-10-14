package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleAgreementViews {
    private PaymentScheduleAgreementViews() {}

    public static PaymentScheduleAgreementView toPaymentScheduleAgreementView(PaymentScheduleAgreement item) {
        return new PaymentScheduleAgreementView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getCurrency(), 120),
                item.getInvoiceRef(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getRetries()),
                item.getLedgerCode(),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleAgreementView> toPaymentScheduleAgreementViews(List<PaymentScheduleAgreement> items) {
        List<PaymentScheduleAgreementView> views = new ArrayList<>();
        for (PaymentScheduleAgreement item : items) {
            views.add(toPaymentScheduleAgreementView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleAgreementView(PaymentScheduleAgreementView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedWindowDays + (double) parsedRetries;
    }
}
