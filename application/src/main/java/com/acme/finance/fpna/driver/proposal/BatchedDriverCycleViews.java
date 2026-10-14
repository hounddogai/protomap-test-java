package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedDriverCycleViews {
    private BatchedDriverCycleViews() {}

    public static BatchedDriverCycleView toBatchedDriverCycleView(BatchedDriverCycle item) {
        return new BatchedDriverCycleView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getGlAccount(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getRegion(),
                item.getNotes(),
                item.getName(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedDriverCycleView> toBatchedDriverCycleViews(List<BatchedDriverCycle> items) {
        List<BatchedDriverCycleView> views = new ArrayList<>();
        for (BatchedDriverCycle item : items) {
            views.add(toBatchedDriverCycleView(item));
        }
        return views;
    }

    public static double sumBatchedDriverCycleView(BatchedDriverCycleView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedFxRate + (double) parsedWindowDays;
    }
}
