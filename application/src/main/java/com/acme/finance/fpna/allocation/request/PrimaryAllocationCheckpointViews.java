package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryAllocationCheckpointViews {
    private PrimaryAllocationCheckpointViews() {}

    public static PrimaryAllocationCheckpointView toPrimaryAllocationCheckpointView(PrimaryAllocationCheckpoint item) {
        return new PrimaryAllocationCheckpointView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCurrency(),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryAllocationCheckpointView> toPrimaryAllocationCheckpointViews(List<PrimaryAllocationCheckpoint> items) {
        List<PrimaryAllocationCheckpointView> views = new ArrayList<>();
        for (PrimaryAllocationCheckpoint item : items) {
            views.add(toPrimaryAllocationCheckpointView(item));
        }
        return views;
    }

    public static double sumPrimaryAllocationCheckpointView(PrimaryAllocationCheckpointView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedThreshold + parsedAmount;
    }
}
