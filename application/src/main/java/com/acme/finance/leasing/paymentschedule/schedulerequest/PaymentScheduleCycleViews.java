package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleCycleViews {
    private PaymentScheduleCycleViews() {}

    public static PaymentScheduleCycleView toPaymentScheduleCycleView(PaymentScheduleCycle item) {
        return new PaymentScheduleCycleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleCycleView> toPaymentScheduleCycleViews(List<PaymentScheduleCycle> items) {
        List<PaymentScheduleCycleView> views = new ArrayList<>();
        for (PaymentScheduleCycle item : items) {
            views.add(toPaymentScheduleCycleView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleCycleView(PaymentScheduleCycleView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedVersion + (double) parsedWindowDays + (double) parsedQuantity;
    }
}
