package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleSnapshotViews {
    private PaymentScheduleSnapshotViews() {}

    public static PaymentScheduleSnapshotView toPaymentScheduleSnapshotView(PaymentScheduleSnapshot item) {
        return new PaymentScheduleSnapshotView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getUnit(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getContactEmail(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleSnapshotView> toPaymentScheduleSnapshotViews(List<PaymentScheduleSnapshot> items) {
        List<PaymentScheduleSnapshotView> views = new ArrayList<>();
        for (PaymentScheduleSnapshot item : items) {
            views.add(toPaymentScheduleSnapshotView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleSnapshotView(PaymentScheduleSnapshotView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedLimit + parsedExposure + parsedRate;
    }
}
