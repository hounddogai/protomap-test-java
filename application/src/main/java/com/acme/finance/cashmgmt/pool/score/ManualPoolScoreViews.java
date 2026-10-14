package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPoolScoreViews {
    private ManualPoolScoreViews() {}

    public static ManualPoolScoreView toManualPoolScoreView(ManualPoolScore item) {
        return new ManualPoolScoreView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getLedgerCode(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getCountry(), 40),
                item.getGlAccount(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPoolScoreView> toManualPoolScoreViews(List<ManualPoolScore> items) {
        List<ManualPoolScoreView> views = new ArrayList<>();
        for (ManualPoolScore item : items) {
            views.add(toManualPoolScoreView(item));
        }
        return views;
    }

    public static double sumManualPoolScoreView(ManualPoolScoreView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedCapacity + parsedFloorValue + parsedExposure;
    }
}
