package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusReservationViews {
    private NexusReservationViews() {}

    public static NexusReservationView toNexusReservationView(NexusReservation item) {
        return new NexusReservationView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getCreatedAt()),
                item.getUnit(),
                Text.truncate(item.getLocale(), 120),
                item.getRegion(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getChannel(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusReservationView> toNexusReservationViews(List<NexusReservation> items) {
        List<NexusReservationView> views = new ArrayList<>();
        for (NexusReservation item : items) {
            views.add(toNexusReservationView(item));
        }
        return views;
    }

    public static double sumNexusReservationView(NexusReservationView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedCreatedAt + (double) parsedRetries + parsedThreshold;
    }
}
