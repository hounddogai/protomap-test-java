package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseEstimateViews {
    private LeaseEstimateViews() {}

    public static LeaseEstimateView toLeaseEstimateView(LeaseEstimate item) {
        return new LeaseEstimateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getDescription(), 80),
                item.getOwnerId(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseEstimateView> toLeaseEstimateViews(List<LeaseEstimate> items) {
        List<LeaseEstimateView> views = new ArrayList<>();
        for (LeaseEstimate item : items) {
            views.add(toLeaseEstimateView(item));
        }
        return views;
    }

    public static double sumLeaseEstimateView(LeaseEstimateView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
