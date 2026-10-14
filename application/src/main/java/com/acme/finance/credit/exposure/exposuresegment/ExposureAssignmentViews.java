package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureAssignmentViews {
    private ExposureAssignmentViews() {}

    public static ExposureAssignmentView toExposureAssignmentView(ExposureAssignment item) {
        return new ExposureAssignmentView(
                item.getCode(),
                item.getLabel(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getContactEmail(),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureAssignmentView> toExposureAssignmentViews(List<ExposureAssignment> items) {
        List<ExposureAssignmentView> views = new ArrayList<>();
        for (ExposureAssignment item : items) {
            views.add(toExposureAssignmentView(item));
        }
        return views;
    }

    public static double sumExposureAssignmentView(ExposureAssignmentView view) {
        double parsedCost = Double.parseDouble(view.cost());
        return parsedCost;
    }
}
