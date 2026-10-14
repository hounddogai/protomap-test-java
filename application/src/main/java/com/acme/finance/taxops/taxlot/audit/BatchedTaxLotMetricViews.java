package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedTaxLotMetricViews {
    private BatchedTaxLotMetricViews() {}

    public static BatchedTaxLotMetricView toBatchedTaxLotMetricView(BatchedTaxLotMetric item) {
        return new BatchedTaxLotMetricView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isArchived()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getCurrency(), 40),
                item.getContactEmail(),
                item.getCountry(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedTaxLotMetricView> toBatchedTaxLotMetricViews(List<BatchedTaxLotMetric> items) {
        List<BatchedTaxLotMetricView> views = new ArrayList<>();
        for (BatchedTaxLotMetric item : items) {
            views.add(toBatchedTaxLotMetricView(item));
        }
        return views;
    }

    public static double sumBatchedTaxLotMetricView(BatchedTaxLotMetricView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedSequence + parsedExposure + (double) parsedDurationMinutes;
    }
}
