package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualBillingPolicyViews {
    private ManualBillingPolicyViews() {}

    public static ManualBillingPolicyView toManualBillingPolicyView(ManualBillingPolicy item) {
        return new ManualBillingPolicyView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getTimezone(), 80),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualBillingPolicyView> toManualBillingPolicyViews(List<ManualBillingPolicy> items) {
        List<ManualBillingPolicyView> views = new ArrayList<>();
        for (ManualBillingPolicy item : items) {
            views.add(toManualBillingPolicyView(item));
        }
        return views;
    }

    public static double sumManualBillingPolicyView(ManualBillingPolicyView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedBatchSize + (double) parsedTenorDays;
    }
}
