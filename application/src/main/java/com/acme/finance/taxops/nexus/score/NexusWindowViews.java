package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusWindowViews {
    private NexusWindowViews() {}

    public static NexusWindowView toNexusWindowView(NexusWindow item) {
        return new NexusWindowView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getReviewer(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getPhone(), 40),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getChannel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusWindowView> toNexusWindowViews(List<NexusWindow> items) {
        List<NexusWindowView> views = new ArrayList<>();
        for (NexusWindow item : items) {
            views.add(toNexusWindowView(item));
        }
        return views;
    }

    public static double sumNexusWindowView(NexusWindowView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedEndsAt + (double) parsedPriority + (double) parsedWindowDays;
    }
}
