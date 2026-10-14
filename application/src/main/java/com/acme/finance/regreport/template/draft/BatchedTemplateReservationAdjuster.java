package com.acme.finance.regreport.template.draft;

/** One step of the batched template reservation calculation. */
public interface BatchedTemplateReservationAdjuster {
    String describe();

    double adjust(BatchedTemplateReservation item, double value);
}
