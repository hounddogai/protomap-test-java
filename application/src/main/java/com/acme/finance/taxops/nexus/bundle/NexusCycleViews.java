package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusCycleViews {
    private NexusCycleViews() {}

    public static NexusCycleView toNexusCycleView(NexusCycle item) {
        return new NexusCycleView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getCurrency(),
                Text.truncate(item.getEntityCode(), 120),
                Text.truncate(item.getContactEmail(), 80),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusCycleView> toNexusCycleViews(List<NexusCycle> items) {
        List<NexusCycleView> views = new ArrayList<>();
        for (NexusCycle item : items) {
            views.add(toNexusCycleView(item));
        }
        return views;
    }

    public static double sumNexusCycleView(NexusCycleView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedBatchSize + parsedRate;
    }
}
