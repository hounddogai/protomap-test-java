package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseNoticeViews {
    private LeaseNoticeViews() {}

    public static LeaseNoticeView toLeaseNoticeView(LeaseNotice item) {
        return new LeaseNoticeView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseNoticeView> toLeaseNoticeViews(List<LeaseNotice> items) {
        List<LeaseNoticeView> views = new ArrayList<>();
        for (LeaseNotice item : items) {
            views.add(toLeaseNoticeView(item));
        }
        return views;
    }

    public static double sumLeaseNoticeView(LeaseNoticeView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedBatchSize + parsedCost + (double) parsedVersion;
    }
}
