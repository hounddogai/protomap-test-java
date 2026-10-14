package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledAllocationExceptionViews {
    private ScheduledAllocationExceptionViews() {}

    public static ScheduledAllocationExceptionView toScheduledAllocationExceptionView(ScheduledAllocationException item) {
        return new ScheduledAllocationExceptionView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getOwnerId(), 40),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledAllocationExceptionView> toScheduledAllocationExceptionViews(List<ScheduledAllocationException> items) {
        List<ScheduledAllocationExceptionView> views = new ArrayList<>();
        for (ScheduledAllocationException item : items) {
            views.add(toScheduledAllocationExceptionView(item));
        }
        return views;
    }

    public static double sumScheduledAllocationExceptionView(ScheduledAllocationExceptionView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCeiling;
    }
}
