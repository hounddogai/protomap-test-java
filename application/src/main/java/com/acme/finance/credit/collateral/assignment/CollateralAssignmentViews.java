package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralAssignmentViews {
    private CollateralAssignmentViews() {}

    public static CollateralAssignmentView toCollateralAssignmentView(CollateralAssignment item) {
        return new CollateralAssignmentView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getSummary(), 64),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralAssignmentView> toCollateralAssignmentViews(List<CollateralAssignment> items) {
        List<CollateralAssignmentView> views = new ArrayList<>();
        for (CollateralAssignment item : items) {
            views.add(toCollateralAssignmentView(item));
        }
        return views;
    }

    public static double sumCollateralAssignmentView(CollateralAssignmentView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedCapacity + (double) parsedExpiresAt + parsedRate;
    }
}
