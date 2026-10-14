package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryPaymentScheduleItemViews {
    private PrimaryPaymentScheduleItemViews() {}

    public static PrimaryPaymentScheduleItemView toPrimaryPaymentScheduleItemView(PrimaryPaymentScheduleItem item) {
        return new PrimaryPaymentScheduleItemView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getSummary(),
                Text.truncate(item.getCategory(), 40),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryPaymentScheduleItemView> toPrimaryPaymentScheduleItemViews(List<PrimaryPaymentScheduleItem> items) {
        List<PrimaryPaymentScheduleItemView> views = new ArrayList<>();
        for (PrimaryPaymentScheduleItem item : items) {
            views.add(toPrimaryPaymentScheduleItemView(item));
        }
        return views;
    }

    public static double sumPrimaryPaymentScheduleItemView(PrimaryPaymentScheduleItemView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedCapacity + parsedBudget + parsedInterestRate;
    }
}
