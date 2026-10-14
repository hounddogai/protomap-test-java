package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPlanVersionThresholdViews {
    private TieredPlanVersionThresholdViews() {}

    public static TieredPlanVersionThresholdView toTieredPlanVersionThresholdView(TieredPlanVersionThreshold item) {
        return new TieredPlanVersionThresholdView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isApproved()),
                item.getPhone(),
                item.getDescription(),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPlanVersionThresholdView> toTieredPlanVersionThresholdViews(List<TieredPlanVersionThreshold> items) {
        List<TieredPlanVersionThresholdView> views = new ArrayList<>();
        for (TieredPlanVersionThreshold item : items) {
            views.add(toTieredPlanVersionThresholdView(item));
        }
        return views;
    }

    public static double sumTieredPlanVersionThresholdView(TieredPlanVersionThresholdView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedBatchSize + parsedMinimum;
    }
}
