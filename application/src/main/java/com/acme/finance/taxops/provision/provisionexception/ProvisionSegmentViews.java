package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionSegmentViews {
    private ProvisionSegmentViews() {}

    public static ProvisionSegmentView toProvisionSegmentView(ProvisionSegment item) {
        return new ProvisionSegmentView(
                item.getCode(),
                item.getTitle(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getRetries()),
                item.getDescription(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionSegmentView> toProvisionSegmentViews(List<ProvisionSegment> items) {
        List<ProvisionSegmentView> views = new ArrayList<>();
        for (ProvisionSegment item : items) {
            views.add(toProvisionSegmentView(item));
        }
        return views;
    }

    public static double sumProvisionSegmentView(ProvisionSegmentView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedWeight + (double) parsedRetries + parsedExposure;
    }
}
