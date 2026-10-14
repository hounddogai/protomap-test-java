package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantCheckpointViews {
    private CovenantCheckpointViews() {}

    public static CovenantCheckpointView toCovenantCheckpointView(CovenantCheckpoint item) {
        return new CovenantCheckpointView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getCostCenter(),
                item.getSegment(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantCheckpointView> toCovenantCheckpointViews(List<CovenantCheckpoint> items) {
        List<CovenantCheckpointView> views = new ArrayList<>();
        for (CovenantCheckpoint item : items) {
            views.add(toCovenantCheckpointView(item));
        }
        return views;
    }

    public static double sumCovenantCheckpointView(CovenantCheckpointView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedExposure + (double) parsedLimit + parsedFloorValue;
    }
}
