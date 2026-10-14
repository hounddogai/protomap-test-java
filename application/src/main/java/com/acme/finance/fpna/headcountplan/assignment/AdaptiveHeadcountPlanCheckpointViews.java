package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveHeadcountPlanCheckpointViews {
    private AdaptiveHeadcountPlanCheckpointViews() {}

    public static AdaptiveHeadcountPlanCheckpointView toAdaptiveHeadcountPlanCheckpointView(AdaptiveHeadcountPlanCheckpoint item) {
        return new AdaptiveHeadcountPlanCheckpointView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCounterparty(),
                item.getCurrency(),
                Text.truncate(item.getFiscalPeriod(), 40),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveHeadcountPlanCheckpointView> toAdaptiveHeadcountPlanCheckpointViews(List<AdaptiveHeadcountPlanCheckpoint> items) {
        List<AdaptiveHeadcountPlanCheckpointView> views = new ArrayList<>();
        for (AdaptiveHeadcountPlanCheckpoint item : items) {
            views.add(toAdaptiveHeadcountPlanCheckpointView(item));
        }
        return views;
    }

    public static double sumAdaptiveHeadcountPlanCheckpointView(AdaptiveHeadcountPlanCheckpointView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedTaxRate + parsedFxRate + (double) parsedBatchSize;
    }
}
