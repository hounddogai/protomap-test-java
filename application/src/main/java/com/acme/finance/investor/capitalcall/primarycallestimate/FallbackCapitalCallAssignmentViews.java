package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCapitalCallAssignmentViews {
    private FallbackCapitalCallAssignmentViews() {}

    public static FallbackCapitalCallAssignmentView toFallbackCapitalCallAssignmentView(FallbackCapitalCallAssignment item) {
        return new FallbackCapitalCallAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackCapitalCallAssignmentView> toFallbackCapitalCallAssignmentViews(List<FallbackCapitalCallAssignment> items) {
        List<FallbackCapitalCallAssignmentView> views = new ArrayList<>();
        for (FallbackCapitalCallAssignment item : items) {
            views.add(toFallbackCapitalCallAssignmentView(item));
        }
        return views;
    }

    public static double sumFallbackCapitalCallAssignmentView(FallbackCapitalCallAssignmentView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedEndsAt + (double) parsedWindowDays + parsedFloorValue;
    }
}
