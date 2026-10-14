package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAllocationCheckpointViews {
    private GlobalAllocationCheckpointViews() {}

    public static GlobalAllocationCheckpointView toGlobalAllocationCheckpointView(GlobalAllocationCheckpoint item) {
        return new GlobalAllocationCheckpointView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getDescription(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalAllocationCheckpointView> toGlobalAllocationCheckpointViews(List<GlobalAllocationCheckpoint> items) {
        List<GlobalAllocationCheckpointView> views = new ArrayList<>();
        for (GlobalAllocationCheckpoint item : items) {
            views.add(toGlobalAllocationCheckpointView(item));
        }
        return views;
    }

    public static double sumGlobalAllocationCheckpointView(GlobalAllocationCheckpointView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedVersion + (double) parsedQuantity + (double) parsedEndsAt;
    }
}
