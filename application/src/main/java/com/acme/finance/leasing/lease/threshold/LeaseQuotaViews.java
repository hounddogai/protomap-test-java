package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseQuotaViews {
    private LeaseQuotaViews() {}

    public static LeaseQuotaView toLeaseQuotaView(LeaseQuota item) {
        return new LeaseQuotaView(
                item.getCode(),
                item.getLabel(),
                item.getRegion(),
                Text.truncate(item.getCategory(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseQuotaView> toLeaseQuotaViews(List<LeaseQuota> items) {
        List<LeaseQuotaView> views = new ArrayList<>();
        for (LeaseQuota item : items) {
            views.add(toLeaseQuotaView(item));
        }
        return views;
    }

    public static double sumLeaseQuotaView(LeaseQuotaView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
