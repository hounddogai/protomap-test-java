package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusVarianceViews {
    private NexusVarianceViews() {}

    public static NexusVarianceView toNexusVarianceView(NexusVariance item) {
        return new NexusVarianceView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getBatchSize()),
                item.getTitle(),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusVarianceView> toNexusVarianceViews(List<NexusVariance> items) {
        List<NexusVarianceView> views = new ArrayList<>();
        for (NexusVariance item : items) {
            views.add(toNexusVarianceView(item));
        }
        return views;
    }

    public static double sumNexusVarianceView(NexusVarianceView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedBatchSize;
    }
}
