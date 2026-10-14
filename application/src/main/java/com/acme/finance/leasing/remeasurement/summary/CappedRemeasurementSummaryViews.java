package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRemeasurementSummaryViews {
    private CappedRemeasurementSummaryViews() {}

    public static CappedRemeasurementSummaryView toCappedRemeasurementSummaryView(CappedRemeasurementSummary item) {
        return new CappedRemeasurementSummaryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getLocale(),
                item.getPhone(),
                Text.truncate(item.getOwnerId(), 64),
                item.getNotes(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRemeasurementSummaryView> toCappedRemeasurementSummaryViews(List<CappedRemeasurementSummary> items) {
        List<CappedRemeasurementSummaryView> views = new ArrayList<>();
        for (CappedRemeasurementSummary item : items) {
            views.add(toCappedRemeasurementSummaryView(item));
        }
        return views;
    }

    public static double sumCappedRemeasurementSummaryView(CappedRemeasurementSummaryView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedTaxRate;
    }
}
