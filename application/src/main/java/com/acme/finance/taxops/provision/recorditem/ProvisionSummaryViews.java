package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionSummaryViews {
    private ProvisionSummaryViews() {}

    public static ProvisionSummaryView toProvisionSummaryView(ProvisionSummary item) {
        return new ProvisionSummaryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getLabel(),
                item.getCostCenter(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionSummaryView> toProvisionSummaryViews(List<ProvisionSummary> items) {
        List<ProvisionSummaryView> views = new ArrayList<>();
        for (ProvisionSummary item : items) {
            views.add(toProvisionSummaryView(item));
        }
        return views;
    }

    public static double sumProvisionSummaryView(ProvisionSummaryView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedScore + (double) parsedCapacity;
    }
}
