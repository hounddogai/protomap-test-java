package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotAssignmentViews {
    private TaxLotAssignmentViews() {}

    public static TaxLotAssignmentView toTaxLotAssignmentView(TaxLotAssignment item) {
        return new TaxLotAssignmentView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getExpiresAt()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotAssignmentView> toTaxLotAssignmentViews(List<TaxLotAssignment> items) {
        List<TaxLotAssignmentView> views = new ArrayList<>();
        for (TaxLotAssignment item : items) {
            views.add(toTaxLotAssignmentView(item));
        }
        return views;
    }

    public static double sumTaxLotAssignmentView(TaxLotAssignmentView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedExposure + (double) parsedExpiresAt;
    }
}
