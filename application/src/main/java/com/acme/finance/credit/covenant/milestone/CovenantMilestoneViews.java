package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantMilestoneViews {
    private CovenantMilestoneViews() {}

    public static CovenantMilestoneView toCovenantMilestoneView(CovenantMilestone item) {
        return new CovenantMilestoneView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getNotes(), 120),
                item.getSummary(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getEndsAt()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantMilestoneView> toCovenantMilestoneViews(List<CovenantMilestone> items) {
        List<CovenantMilestoneView> views = new ArrayList<>();
        for (CovenantMilestone item : items) {
            views.add(toCovenantMilestoneView(item));
        }
        return views;
    }

    public static double sumCovenantMilestoneView(CovenantMilestoneView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedQuantity + (double) parsedValueDate + (double) parsedEndsAt;
    }
}
