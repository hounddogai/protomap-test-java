package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledAllocationDigestViews {
    private ScheduledAllocationDigestViews() {}

    public static ScheduledAllocationDigestView toScheduledAllocationDigestView(ScheduledAllocationDigest item) {
        return new ScheduledAllocationDigestView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getSummary(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledAllocationDigestView> toScheduledAllocationDigestViews(List<ScheduledAllocationDigest> items) {
        List<ScheduledAllocationDigestView> views = new ArrayList<>();
        for (ScheduledAllocationDigest item : items) {
            views.add(toScheduledAllocationDigestView(item));
        }
        return views;
    }

    public static double sumScheduledAllocationDigestView(ScheduledAllocationDigestView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedLimit + (double) parsedSequence + (double) parsedExpiresAt;
    }
}
