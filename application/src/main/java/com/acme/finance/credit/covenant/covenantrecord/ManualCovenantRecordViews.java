package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCovenantRecordViews {
    private ManualCovenantRecordViews() {}

    public static ManualCovenantRecordView toManualCovenantRecordView(ManualCovenantRecord item) {
        return new ManualCovenantRecordView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualCovenantRecordView> toManualCovenantRecordViews(List<ManualCovenantRecord> items) {
        List<ManualCovenantRecordView> views = new ArrayList<>();
        for (ManualCovenantRecord item : items) {
            views.add(toManualCovenantRecordView(item));
        }
        return views;
    }

    public static double sumManualCovenantRecordView(ManualCovenantRecordView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedCapacity + (double) parsedBatchSize + parsedInterestRate;
    }
}
