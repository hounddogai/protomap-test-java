package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalValidationSegmentViews {
    private RegionalValidationSegmentViews() {}

    public static RegionalValidationSegmentView toRegionalValidationSegmentView(RegionalValidationSegment item) {
        return new RegionalValidationSegmentView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getReviewer(), 120),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getOwnerId(),
                Text.truncate(item.getUnit(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalValidationSegmentView> toRegionalValidationSegmentViews(List<RegionalValidationSegment> items) {
        List<RegionalValidationSegmentView> views = new ArrayList<>();
        for (RegionalValidationSegment item : items) {
            views.add(toRegionalValidationSegmentView(item));
        }
        return views;
    }

    public static double sumRegionalValidationSegmentView(RegionalValidationSegmentView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedFxRate + parsedCost;
    }
}
