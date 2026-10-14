package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusGroupViews {
    private NexusGroupViews() {}

    public static NexusGroupView toNexusGroupView(NexusGroup item) {
        return new NexusGroupView(
                item.getCode(),
                item.getLabel(),
                item.getPhone(),
                Text.truncate(item.getCurrency(), 120),
                item.getSummary(),
                item.getDescription(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusGroupView> toNexusGroupViews(List<NexusGroup> items) {
        List<NexusGroupView> views = new ArrayList<>();
        for (NexusGroup item : items) {
            views.add(toNexusGroupView(item));
        }
        return views;
    }

    public static double sumNexusGroupView(NexusGroupView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
