package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPaymentScheduleManifestViews {
    private BatchedPaymentScheduleManifestViews() {}

    public static BatchedPaymentScheduleManifestView toBatchedPaymentScheduleManifestView(BatchedPaymentScheduleManifest item) {
        return new BatchedPaymentScheduleManifestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getGraceDays()),
                item.getSegment(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPaymentScheduleManifestView> toBatchedPaymentScheduleManifestViews(List<BatchedPaymentScheduleManifest> items) {
        List<BatchedPaymentScheduleManifestView> views = new ArrayList<>();
        for (BatchedPaymentScheduleManifest item : items) {
            views.add(toBatchedPaymentScheduleManifestView(item));
        }
        return views;
    }

    public static double sumBatchedPaymentScheduleManifestView(BatchedPaymentScheduleManifestView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedAmount + parsedDiscount + (double) parsedLimit;
    }
}
