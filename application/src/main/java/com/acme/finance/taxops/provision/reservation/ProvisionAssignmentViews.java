package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionAssignmentViews {
    private ProvisionAssignmentViews() {}

    public static ProvisionAssignmentView toProvisionAssignmentView(ProvisionAssignment item) {
        return new ProvisionAssignmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getChecksum(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionAssignmentView> toProvisionAssignmentViews(List<ProvisionAssignment> items) {
        List<ProvisionAssignmentView> views = new ArrayList<>();
        for (ProvisionAssignment item : items) {
            views.add(toProvisionAssignmentView(item));
        }
        return views;
    }

    public static double sumProvisionAssignmentView(ProvisionAssignmentView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedRevision + parsedDiscount + (double) parsedTenorDays;
    }
}
