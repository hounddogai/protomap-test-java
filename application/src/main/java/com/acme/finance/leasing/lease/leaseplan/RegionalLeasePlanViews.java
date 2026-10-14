package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalLeasePlanViews {
    private RegionalLeasePlanViews() {}

    public static RegionalLeasePlanView toRegionalLeasePlanView(RegionalLeasePlan item) {
        return new RegionalLeasePlanView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalLeasePlanView> toRegionalLeasePlanViews(List<RegionalLeasePlan> items) {
        List<RegionalLeasePlanView> views = new ArrayList<>();
        for (RegionalLeasePlan item : items) {
            views.add(toRegionalLeasePlanView(item));
        }
        return views;
    }

    public static double sumRegionalLeasePlanView(RegionalLeasePlanView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return (double) parsedValueDate + parsedRate + (double) parsedRevision;
    }
}
