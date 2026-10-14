package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPaymentScheduleRequestViews {
    private PendingPaymentScheduleRequestViews() {}

    public static PendingPaymentScheduleRequestView toPendingPaymentScheduleRequestView(PendingPaymentScheduleRequest item) {
        return new PendingPaymentScheduleRequestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getCounterparty(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingPaymentScheduleRequestView> toPendingPaymentScheduleRequestViews(List<PendingPaymentScheduleRequest> items) {
        List<PendingPaymentScheduleRequestView> views = new ArrayList<>();
        for (PendingPaymentScheduleRequest item : items) {
            views.add(toPendingPaymentScheduleRequestView(item));
        }
        return views;
    }

    public static double sumPendingPaymentScheduleRequestView(PendingPaymentScheduleRequestView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedInterestRate;
    }
}
