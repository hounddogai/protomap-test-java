package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalNavBatchViews {
    private GlobalNavBatchViews() {}

    public static GlobalNavBatchView toGlobalNavBatchView(GlobalNavBatch item) {
        return new GlobalNavBatchView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getNotes(),
                Text.truncate(item.getContactEmail(), 64),
                Text.truncate(item.getCategory(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getRevision()),
                item.getTimezone(),
                Text.truncate(item.getDescription(), 64),
                Text.truncate(item.getLocale(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalNavBatchView> toGlobalNavBatchViews(List<GlobalNavBatch> items) {
        List<GlobalNavBatchView> views = new ArrayList<>();
        for (GlobalNavBatch item : items) {
            views.add(toGlobalNavBatchView(item));
        }
        return views;
    }

    public static double sumGlobalNavBatchView(GlobalNavBatchView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedFloorValue + (double) parsedRevision;
    }
}
