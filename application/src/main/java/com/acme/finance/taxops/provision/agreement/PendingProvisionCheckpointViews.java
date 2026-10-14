package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingProvisionCheckpointViews {
    private PendingProvisionCheckpointViews() {}

    public static PendingProvisionCheckpointView toPendingProvisionCheckpointView(PendingProvisionCheckpoint item) {
        return new PendingProvisionCheckpointView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getQuantity()),
                item.getDescription(),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingProvisionCheckpointView> toPendingProvisionCheckpointViews(List<PendingProvisionCheckpoint> items) {
        List<PendingProvisionCheckpointView> views = new ArrayList<>();
        for (PendingProvisionCheckpoint item : items) {
            views.add(toPendingProvisionCheckpointView(item));
        }
        return views;
    }

    public static double sumPendingProvisionCheckpointView(PendingProvisionCheckpointView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedLimit + parsedDiscount + (double) parsedQuantity;
    }
}
