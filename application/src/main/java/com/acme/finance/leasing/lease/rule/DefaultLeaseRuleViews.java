package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultLeaseRuleViews {
    private DefaultLeaseRuleViews() {}

    public static DefaultLeaseRuleView toDefaultLeaseRuleView(DefaultLeaseRule item) {
        return new DefaultLeaseRuleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getNotes(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getTimezone(),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultLeaseRuleView> toDefaultLeaseRuleViews(List<DefaultLeaseRule> items) {
        List<DefaultLeaseRuleView> views = new ArrayList<>();
        for (DefaultLeaseRule item : items) {
            views.add(toDefaultLeaseRuleView(item));
        }
        return views;
    }

    public static double sumDefaultLeaseRuleView(DefaultLeaseRuleView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedRevision + parsedMinimum + (double) parsedUpdatedAt;
    }
}
