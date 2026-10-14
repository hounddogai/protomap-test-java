package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingAssignmentViews {
    private BillingAssignmentViews() {}

    public static BillingAssignmentView toBillingAssignmentView(BillingAssignment item) {
        return new BillingAssignmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                item.getName(),
                item.getPhone(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingAssignmentView> toBillingAssignmentViews(List<BillingAssignment> items) {
        List<BillingAssignmentView> views = new ArrayList<>();
        for (BillingAssignment item : items) {
            views.add(toBillingAssignmentView(item));
        }
        return views;
    }

    public static double sumBillingAssignmentView(BillingAssignmentView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedCapacity;
    }
}
