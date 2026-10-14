package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseRecordViews {
    private PeriodCloseRecordViews() {}

    public static PeriodCloseRecordView toPeriodCloseRecordView(PeriodCloseRecord item) {
        return new PeriodCloseRecordView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getDescription(),
                item.getNotes(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getChecksum(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseRecordView> toPeriodCloseRecordViews(List<PeriodCloseRecord> items) {
        List<PeriodCloseRecordView> views = new ArrayList<>();
        for (PeriodCloseRecord item : items) {
            views.add(toPeriodCloseRecordView(item));
        }
        return views;
    }

    public static double sumPeriodCloseRecordView(PeriodCloseRecordView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedLimit + parsedFloorValue;
    }
}
