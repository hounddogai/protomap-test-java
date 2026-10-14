package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceAssignmentViews {
    private StandalonePriceAssignmentViews() {}

    public static StandalonePriceAssignmentView toStandalonePriceAssignmentView(StandalonePriceAssignment item) {
        return new StandalonePriceAssignmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getFiscalPeriod(), 120),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getSegment(), 64),
                Text.truncate(item.getExternalRef(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceAssignmentView> toStandalonePriceAssignmentViews(List<StandalonePriceAssignment> items) {
        List<StandalonePriceAssignmentView> views = new ArrayList<>();
        for (StandalonePriceAssignment item : items) {
            views.add(toStandalonePriceAssignmentView(item));
        }
        return views;
    }

    public static double sumStandalonePriceAssignmentView(StandalonePriceAssignmentView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedQuantity + parsedMaximum;
    }
}
