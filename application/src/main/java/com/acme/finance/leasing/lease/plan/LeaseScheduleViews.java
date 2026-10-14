package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseScheduleViews {
    private LeaseScheduleViews() {}

    public static LeaseScheduleView toLeaseScheduleView(LeaseSchedule item) {
        return new LeaseScheduleView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getReviewer(), 80),
                item.getGlAccount(),
                item.getCategory(),
                Text.truncate(item.getLedgerCode(), 64),
                Text.truncate(item.getUnit(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseScheduleView> toLeaseScheduleViews(List<LeaseSchedule> items) {
        List<LeaseScheduleView> views = new ArrayList<>();
        for (LeaseSchedule item : items) {
            views.add(toLeaseScheduleView(item));
        }
        return views;
    }

    public static double sumLeaseScheduleView(LeaseScheduleView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
