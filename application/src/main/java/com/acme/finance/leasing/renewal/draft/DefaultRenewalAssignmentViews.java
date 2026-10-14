package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultRenewalAssignmentViews {
    private DefaultRenewalAssignmentViews() {}

    public static DefaultRenewalAssignmentView toDefaultRenewalAssignmentView(DefaultRenewalAssignment item) {
        return new DefaultRenewalAssignmentView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getOwnerId(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getTimezone(), 64),
                item.getContactEmail(),
                Text.truncate(item.getNotes(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getCurrency(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultRenewalAssignmentView> toDefaultRenewalAssignmentViews(List<DefaultRenewalAssignment> items) {
        List<DefaultRenewalAssignmentView> views = new ArrayList<>();
        for (DefaultRenewalAssignment item : items) {
            views.add(toDefaultRenewalAssignmentView(item));
        }
        return views;
    }

    public static double sumDefaultRenewalAssignmentView(DefaultRenewalAssignmentView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedMinimum + parsedCost;
    }
}
