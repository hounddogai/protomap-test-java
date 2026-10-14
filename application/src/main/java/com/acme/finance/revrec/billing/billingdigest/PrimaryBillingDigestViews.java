package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryBillingDigestViews {
    private PrimaryBillingDigestViews() {}

    public static PrimaryBillingDigestView toPrimaryBillingDigestView(PrimaryBillingDigest item) {
        return new PrimaryBillingDigestView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryBillingDigestView> toPrimaryBillingDigestViews(List<PrimaryBillingDigest> items) {
        List<PrimaryBillingDigestView> views = new ArrayList<>();
        for (PrimaryBillingDigest item : items) {
            views.add(toPrimaryBillingDigestView(item));
        }
        return views;
    }

    public static double sumPrimaryBillingDigestView(PrimaryBillingDigestView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedWindowDays + (double) parsedBatchSize + (double) parsedValueDate;
    }
}
