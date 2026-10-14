package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantMappingViews {
    private CovenantMappingViews() {}

    public static CovenantMappingView toCovenantMappingView(CovenantMapping item) {
        return new CovenantMappingView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                String.valueOf(item.isVisible()),
                item.getExternalRef(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantMappingView> toCovenantMappingViews(List<CovenantMapping> items) {
        List<CovenantMappingView> views = new ArrayList<>();
        for (CovenantMapping item : items) {
            views.add(toCovenantMappingView(item));
        }
        return views;
    }

    public static double sumCovenantMappingView(CovenantMappingView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedWeight + parsedFloorValue;
    }
}
