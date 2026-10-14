package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeasePolicyViews {
    private LeasePolicyViews() {}

    public static LeasePolicyView toLeasePolicyView(LeasePolicy item) {
        return new LeasePolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getContactEmail(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeasePolicyView> toLeasePolicyViews(List<LeasePolicy> items) {
        List<LeasePolicyView> views = new ArrayList<>();
        for (LeasePolicy item : items) {
            views.add(toLeasePolicyView(item));
        }
        return views;
    }

    public static double sumLeasePolicyView(LeasePolicyView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedTenorDays + parsedMargin + parsedDiscount;
    }
}
