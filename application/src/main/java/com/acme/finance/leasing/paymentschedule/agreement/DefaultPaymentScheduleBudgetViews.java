package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultPaymentScheduleBudgetViews {
    private DefaultPaymentScheduleBudgetViews() {}

    public static DefaultPaymentScheduleBudgetView toDefaultPaymentScheduleBudgetView(DefaultPaymentScheduleBudget item) {
        return new DefaultPaymentScheduleBudgetView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getUnit(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getSource(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultPaymentScheduleBudgetView> toDefaultPaymentScheduleBudgetViews(List<DefaultPaymentScheduleBudget> items) {
        List<DefaultPaymentScheduleBudgetView> views = new ArrayList<>();
        for (DefaultPaymentScheduleBudget item : items) {
            views.add(toDefaultPaymentScheduleBudgetView(item));
        }
        return views;
    }

    public static double sumDefaultPaymentScheduleBudgetView(DefaultPaymentScheduleBudgetView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedExposure + parsedAmount + (double) parsedCreatedAt;
    }
}
