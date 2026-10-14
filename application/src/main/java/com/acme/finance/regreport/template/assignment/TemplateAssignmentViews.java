package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateAssignmentViews {
    private TemplateAssignmentViews() {}

    public static TemplateAssignmentView toTemplateAssignmentView(TemplateAssignment item) {
        return new TemplateAssignmentView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getGraceDays()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateAssignmentView> toTemplateAssignmentViews(List<TemplateAssignment> items) {
        List<TemplateAssignmentView> views = new ArrayList<>();
        for (TemplateAssignment item : items) {
            views.add(toTemplateAssignmentView(item));
        }
        return views;
    }

    public static double sumTemplateAssignmentView(TemplateAssignmentView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedFloorValue + parsedWeight + (double) parsedAttempts;
    }
}
