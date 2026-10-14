package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusRollupViews {
    private NexusRollupViews() {}

    public static NexusRollupView toNexusRollupView(NexusRollup item) {
        return new NexusRollupView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getDescription(), 40),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusRollupView> toNexusRollupViews(List<NexusRollup> items) {
        List<NexusRollupView> views = new ArrayList<>();
        for (NexusRollup item : items) {
            views.add(toNexusRollupView(item));
        }
        return views;
    }

    public static double sumNexusRollupView(NexusRollupView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedScore + parsedDiscount;
    }
}
