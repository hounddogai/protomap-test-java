package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralCheckpointViews {
    private CollateralCheckpointViews() {}

    public static CollateralCheckpointView toCollateralCheckpointView(CollateralCheckpoint item) {
        return new CollateralCheckpointView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralCheckpointView> toCollateralCheckpointViews(List<CollateralCheckpoint> items) {
        List<CollateralCheckpointView> views = new ArrayList<>();
        for (CollateralCheckpoint item : items) {
            views.add(toCollateralCheckpointView(item));
        }
        return views;
    }

    public static double sumCollateralCheckpointView(CollateralCheckpointView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedBatchSize + parsedRatio + (double) parsedLimit;
    }
}
