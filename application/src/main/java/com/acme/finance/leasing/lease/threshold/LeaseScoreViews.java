package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseScoreViews {
    private LeaseScoreViews() {}

    public static LeaseScoreView toLeaseScoreView(LeaseScore item) {
        return new LeaseScoreView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                item.getLedgerCode(),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getRegion(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseScoreView> toLeaseScoreViews(List<LeaseScore> items) {
        List<LeaseScoreView> views = new ArrayList<>();
        for (LeaseScore item : items) {
            views.add(toLeaseScoreView(item));
        }
        return views;
    }

    public static double sumLeaseScoreView(LeaseScoreView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedUpdatedAt + (double) parsedTenorDays;
    }
}
