package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusRequestViews {
    private NexusRequestViews() {}

    public static NexusRequestView toNexusRequestView(NexusRequest item) {
        return new NexusRequestView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 80),
                item.getExternalRef(),
                item.getNotes(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getPhone(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusRequestView> toNexusRequestViews(List<NexusRequest> items) {
        List<NexusRequestView> views = new ArrayList<>();
        for (NexusRequest item : items) {
            views.add(toNexusRequestView(item));
        }
        return views;
    }

    public static double sumNexusRequestView(NexusRequestView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedBatchSize + parsedCeiling;
    }
}
