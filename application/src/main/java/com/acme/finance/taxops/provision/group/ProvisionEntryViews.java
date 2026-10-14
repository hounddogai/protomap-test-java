package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionEntryViews {
    private ProvisionEntryViews() {}

    public static ProvisionEntryView toProvisionEntryView(ProvisionEntry item) {
        return new ProvisionEntryView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getChannel(),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionEntryView> toProvisionEntryViews(List<ProvisionEntry> items) {
        List<ProvisionEntryView> views = new ArrayList<>();
        for (ProvisionEntry item : items) {
            views.add(toProvisionEntryView(item));
        }
        return views;
    }

    public static double sumProvisionEntryView(ProvisionEntryView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedDiscount;
    }
}
