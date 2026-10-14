package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverAdjustmentViews {
    private DriverAdjustmentViews() {}

    public static DriverAdjustmentView toDriverAdjustmentView(DriverAdjustment item) {
        return new DriverAdjustmentView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getChecksum(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getReviewer(), 40),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverAdjustmentView> toDriverAdjustmentViews(List<DriverAdjustment> items) {
        List<DriverAdjustmentView> views = new ArrayList<>();
        for (DriverAdjustment item : items) {
            views.add(toDriverAdjustmentView(item));
        }
        return views;
    }

    public static double sumDriverAdjustmentView(DriverAdjustmentView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedGraceDays + (double) parsedBatchSize;
    }
}
