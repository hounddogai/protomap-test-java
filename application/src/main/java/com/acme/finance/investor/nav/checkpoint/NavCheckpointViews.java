package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavCheckpointViews {
    private NavCheckpointViews() {}

    public static NavCheckpointView toNavCheckpointView(NavCheckpoint item) {
        return new NavCheckpointView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavCheckpointView> toNavCheckpointViews(List<NavCheckpoint> items) {
        List<NavCheckpointView> views = new ArrayList<>();
        for (NavCheckpoint item : items) {
            views.add(toNavCheckpointView(item));
        }
        return views;
    }

    public static double sumNavCheckpointView(NavCheckpointView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedValueDate + (double) parsedCapacity + parsedScore;
    }
}
