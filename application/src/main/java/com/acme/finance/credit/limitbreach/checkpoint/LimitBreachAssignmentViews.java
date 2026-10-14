package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachAssignmentViews {
    private LimitBreachAssignmentViews() {}

    public static LimitBreachAssignmentView toLimitBreachAssignmentView(LimitBreachAssignment item) {
        return new LimitBreachAssignmentView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getLimit()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getChecksum(), 120),
                item.getSummary(),
                item.getContactEmail(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getLabel(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachAssignmentView> toLimitBreachAssignmentViews(List<LimitBreachAssignment> items) {
        List<LimitBreachAssignmentView> views = new ArrayList<>();
        for (LimitBreachAssignment item : items) {
            views.add(toLimitBreachAssignmentView(item));
        }
        return views;
    }

    public static double sumLimitBreachAssignmentView(LimitBreachAssignmentView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedStartsAt + (double) parsedLimit + parsedFloorValue;
    }
}
