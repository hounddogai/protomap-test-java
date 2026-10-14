package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitCheckpointViews {
    private SpendLimitCheckpointViews() {}

    public static SpendLimitCheckpointView toSpendLimitCheckpointView(SpendLimitCheckpoint item) {
        return new SpendLimitCheckpointView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitCheckpointView> toSpendLimitCheckpointViews(List<SpendLimitCheckpoint> items) {
        List<SpendLimitCheckpointView> views = new ArrayList<>();
        for (SpendLimitCheckpoint item : items) {
            views.add(toSpendLimitCheckpointView(item));
        }
        return views;
    }

    public static double sumSpendLimitCheckpointView(SpendLimitCheckpointView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedFxRate;
    }
}
