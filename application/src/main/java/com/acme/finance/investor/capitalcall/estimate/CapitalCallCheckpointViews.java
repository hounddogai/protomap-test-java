package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallCheckpointViews {
    private CapitalCallCheckpointViews() {}

    public static CapitalCallCheckpointView toCapitalCallCheckpointView(CapitalCallCheckpoint item) {
        return new CapitalCallCheckpointView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallCheckpointView> toCapitalCallCheckpointViews(List<CapitalCallCheckpoint> items) {
        List<CapitalCallCheckpointView> views = new ArrayList<>();
        for (CapitalCallCheckpoint item : items) {
            views.add(toCapitalCallCheckpointView(item));
        }
        return views;
    }

    public static double sumCapitalCallCheckpointView(CapitalCallCheckpointView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedFxRate;
    }
}
