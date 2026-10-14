package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedAttestationBatchViews {
    private BatchedAttestationBatchViews() {}

    public static BatchedAttestationBatchView toBatchedAttestationBatchView(BatchedAttestationBatch item) {
        return new BatchedAttestationBatchView(
                item.getCode(),
                item.getName(),
                item.getTimezone(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedAttestationBatchView> toBatchedAttestationBatchViews(List<BatchedAttestationBatch> items) {
        List<BatchedAttestationBatchView> views = new ArrayList<>();
        for (BatchedAttestationBatch item : items) {
            views.add(toBatchedAttestationBatchView(item));
        }
        return views;
    }

    public static double sumBatchedAttestationBatchView(BatchedAttestationBatchView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedDurationMinutes + parsedFloorValue + (double) parsedBatchSize;
    }
}
