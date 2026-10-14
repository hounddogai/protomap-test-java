package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverBatchViews {
    private DriverBatchViews() {}

    public static DriverBatchView toDriverBatchView(DriverBatch item) {
        return new DriverBatchView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getUnit(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverBatchView> toDriverBatchViews(List<DriverBatch> items) {
        List<DriverBatchView> views = new ArrayList<>();
        for (DriverBatch item : items) {
            views.add(toDriverBatchView(item));
        }
        return views;
    }

    public static double sumDriverBatchView(DriverBatchView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedRetries + parsedFxRate;
    }
}
