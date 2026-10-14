package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanAssignmentViews {
    private HeadcountPlanAssignmentViews() {}

    public static HeadcountPlanAssignmentView toHeadcountPlanAssignmentView(HeadcountPlanAssignment item) {
        return new HeadcountPlanAssignmentView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCounterparty(), 40),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanAssignmentView> toHeadcountPlanAssignmentViews(List<HeadcountPlanAssignment> items) {
        List<HeadcountPlanAssignmentView> views = new ArrayList<>();
        for (HeadcountPlanAssignment item : items) {
            views.add(toHeadcountPlanAssignmentView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanAssignmentView(HeadcountPlanAssignmentView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedCreatedAt + parsedCost + (double) parsedVersion;
    }
}
