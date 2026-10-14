package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingPaymentScheduleOverrideViews {
    private RollingPaymentScheduleOverrideViews() {}

    public static RollingPaymentScheduleOverrideView toRollingPaymentScheduleOverrideView(RollingPaymentScheduleOverride item) {
        return new RollingPaymentScheduleOverrideView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getCurrency(), 80),
                Text.truncate(item.getRegion(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingPaymentScheduleOverrideView> toRollingPaymentScheduleOverrideViews(List<RollingPaymentScheduleOverride> items) {
        List<RollingPaymentScheduleOverrideView> views = new ArrayList<>();
        for (RollingPaymentScheduleOverride item : items) {
            views.add(toRollingPaymentScheduleOverrideView(item));
        }
        return views;
    }

    public static double sumRollingPaymentScheduleOverrideView(RollingPaymentScheduleOverrideView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedPriority + (double) parsedCapacity + (double) parsedCreatedAt;
    }
}
