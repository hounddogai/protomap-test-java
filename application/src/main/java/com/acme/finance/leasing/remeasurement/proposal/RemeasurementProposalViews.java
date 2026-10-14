package com.acme.finance.leasing.remeasurement.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementProposalViews {
    private RemeasurementProposalViews() {}

    public static RemeasurementProposalView toRemeasurementProposalView(RemeasurementProposal item) {
        return new RemeasurementProposalView(
                item.getCode(),
                item.getName(),
                item.getSegment(),
                item.getCountry(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getUpdatedAt()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementProposalView> toRemeasurementProposalViews(List<RemeasurementProposal> items) {
        List<RemeasurementProposalView> views = new ArrayList<>();
        for (RemeasurementProposal item : items) {
            views.add(toRemeasurementProposalView(item));
        }
        return views;
    }

    public static double sumRemeasurementProposalView(RemeasurementProposalView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedDurationMinutes + (double) parsedCapacity + (double) parsedUpdatedAt;
    }
}
