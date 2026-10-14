package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementAssignmentViews {
    private RemeasurementAssignmentViews() {}

    public static RemeasurementAssignmentView toRemeasurementAssignmentView(RemeasurementAssignment item) {
        return new RemeasurementAssignmentView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getReviewer(),
                Integer.toString(item.getCapacity()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementAssignmentView> toRemeasurementAssignmentViews(List<RemeasurementAssignment> items) {
        List<RemeasurementAssignmentView> views = new ArrayList<>();
        for (RemeasurementAssignment item : items) {
            views.add(toRemeasurementAssignmentView(item));
        }
        return views;
    }

    public static double sumRemeasurementAssignmentView(RemeasurementAssignmentView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedCapacity + parsedScore;
    }
}
