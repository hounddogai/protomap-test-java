package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineAssignmentViews {
    private CreditLineAssignmentViews() {}

    public static CreditLineAssignmentView toCreditLineAssignmentView(CreditLineAssignment item) {
        return new CreditLineAssignmentView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getReviewer(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineAssignmentView> toCreditLineAssignmentViews(List<CreditLineAssignment> items) {
        List<CreditLineAssignmentView> views = new ArrayList<>();
        for (CreditLineAssignment item : items) {
            views.add(toCreditLineAssignmentView(item));
        }
        return views;
    }

    public static double sumCreditLineAssignmentView(CreditLineAssignmentView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedFloorValue + parsedThreshold + (double) parsedExpiresAt;
    }
}
