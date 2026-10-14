package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseTargetViews {
    private LeaseTargetViews() {}

    public static LeaseTargetView toLeaseTargetView(LeaseTarget item) {
        return new LeaseTargetView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getChecksum(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseTargetView> toLeaseTargetViews(List<LeaseTarget> items) {
        List<LeaseTargetView> views = new ArrayList<>();
        for (LeaseTarget item : items) {
            views.add(toLeaseTargetView(item));
        }
        return views;
    }

    public static double sumLeaseTargetView(LeaseTargetView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedDiscount + parsedPrincipal;
    }
}
