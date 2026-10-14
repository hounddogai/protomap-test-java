package com.acme.finance.regreport.template.draft;

public final class BatchedTemplateReservations {
    private BatchedTemplateReservations() {}

    /** Starts a batched template reservation in status open. */
    public static BatchedTemplateReservation newBatchedTemplateReservation(String code, String name) {
        return new BatchedTemplateReservation(
                code,
                name,
                "",
                0.0,
                0.0,
                0,
                0,
                0.0,
                BatchedTemplateReservationStatus.OPEN);
    }
}
