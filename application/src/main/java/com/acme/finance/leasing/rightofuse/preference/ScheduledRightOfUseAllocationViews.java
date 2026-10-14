package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledRightOfUseAllocationViews {
    private ScheduledRightOfUseAllocationViews() {}

    public static ScheduledRightOfUseAllocationView toScheduledRightOfUseAllocationView(ScheduledRightOfUseAllocation item) {
        return new ScheduledRightOfUseAllocationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledRightOfUseAllocationView> toScheduledRightOfUseAllocationViews(List<ScheduledRightOfUseAllocation> items) {
        List<ScheduledRightOfUseAllocationView> views = new ArrayList<>();
        for (ScheduledRightOfUseAllocation item : items) {
            views.add(toScheduledRightOfUseAllocationView(item));
        }
        return views;
    }

    public static double sumScheduledRightOfUseAllocationView(ScheduledRightOfUseAllocationView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedAttempts + (double) parsedLimit + (double) parsedGraceDays;
    }
}
