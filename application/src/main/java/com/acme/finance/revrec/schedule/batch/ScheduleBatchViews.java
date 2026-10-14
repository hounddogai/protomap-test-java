package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleBatchViews {
    private ScheduleBatchViews() {}

    public static ScheduleBatchView toScheduleBatchView(ScheduleBatch item) {
        return new ScheduleBatchView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Text.truncate(item.getLedgerCode(), 80),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleBatchView> toScheduleBatchViews(List<ScheduleBatch> items) {
        List<ScheduleBatchView> views = new ArrayList<>();
        for (ScheduleBatch item : items) {
            views.add(toScheduleBatchView(item));
        }
        return views;
    }

    public static double sumScheduleBatchView(ScheduleBatchView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedFloorValue;
    }
}
