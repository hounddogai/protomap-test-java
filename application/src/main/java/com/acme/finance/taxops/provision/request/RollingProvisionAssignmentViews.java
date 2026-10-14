package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingProvisionAssignmentViews {
    private RollingProvisionAssignmentViews() {}

    public static RollingProvisionAssignmentView toRollingProvisionAssignmentView(RollingProvisionAssignment item) {
        return new RollingProvisionAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getLocale(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getValueDate()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingProvisionAssignmentView> toRollingProvisionAssignmentViews(List<RollingProvisionAssignment> items) {
        List<RollingProvisionAssignmentView> views = new ArrayList<>();
        for (RollingProvisionAssignment item : items) {
            views.add(toRollingProvisionAssignmentView(item));
        }
        return views;
    }

    public static double sumRollingProvisionAssignmentView(RollingProvisionAssignmentView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return (double) parsedExpiresAt + (double) parsedValueDate + parsedDiscount;
    }
}
