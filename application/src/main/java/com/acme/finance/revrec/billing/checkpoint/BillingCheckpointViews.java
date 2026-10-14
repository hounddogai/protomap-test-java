package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingCheckpointViews {
    private BillingCheckpointViews() {}

    public static BillingCheckpointView toBillingCheckpointView(BillingCheckpoint item) {
        return new BillingCheckpointView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getEntityCode(),
                Text.truncate(item.getExternalRef(), 80),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingCheckpointView> toBillingCheckpointViews(List<BillingCheckpoint> items) {
        List<BillingCheckpointView> views = new ArrayList<>();
        for (BillingCheckpoint item : items) {
            views.add(toBillingCheckpointView(item));
        }
        return views;
    }

    public static double sumBillingCheckpointView(BillingCheckpointView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedPrincipal + parsedAmount + (double) parsedDurationMinutes;
    }
}
