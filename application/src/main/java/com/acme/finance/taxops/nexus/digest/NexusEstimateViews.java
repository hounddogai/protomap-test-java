package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusEstimateViews {
    private NexusEstimateViews() {}

    public static NexusEstimateView toNexusEstimateView(NexusEstimate item) {
        return new NexusEstimateView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                item.getCategory(),
                item.getReviewer(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getLocale(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusEstimateView> toNexusEstimateViews(List<NexusEstimate> items) {
        List<NexusEstimateView> views = new ArrayList<>();
        for (NexusEstimate item : items) {
            views.add(toNexusEstimateView(item));
        }
        return views;
    }

    public static double sumNexusEstimateView(NexusEstimateView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedWindowDays + (double) parsedVersion;
    }
}
