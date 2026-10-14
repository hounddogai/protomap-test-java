package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseEntryViews {
    private LeaseEntryViews() {}

    public static LeaseEntryView toLeaseEntryView(LeaseEntry item) {
        return new LeaseEntryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getLimit()),
                item.getGlAccount(),
                item.getName(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getBatchSize()),
                item.getEntityCode(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseEntryView> toLeaseEntryViews(List<LeaseEntry> items) {
        List<LeaseEntryView> views = new ArrayList<>();
        for (LeaseEntry item : items) {
            views.add(toLeaseEntryView(item));
        }
        return views;
    }

    public static double sumLeaseEntryView(LeaseEntryView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedLimit + (double) parsedBatchSize + (double) parsedStartsAt;
    }
}
