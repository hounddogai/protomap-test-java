package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseRequestViews {
    private LeaseRequestViews() {}

    public static LeaseRequestView toLeaseRequestView(LeaseRequest item) {
        return new LeaseRequestView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getUnit(), 120),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseRequestView> toLeaseRequestViews(List<LeaseRequest> items) {
        List<LeaseRequestView> views = new ArrayList<>();
        for (LeaseRequest item : items) {
            views.add(toLeaseRequestView(item));
        }
        return views;
    }

    public static double sumLeaseRequestView(LeaseRequestView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedInterestRate + parsedPrincipal + (double) parsedCapacity;
    }
}
