package com.acme.finance.regreport.template.draft;

import java.util.List;
import java.util.Optional;

/** Keeps batched template reservations by code. */
public interface BatchedTemplateReservationStore {
    Optional<BatchedTemplateReservation> find(String code);

    void save(BatchedTemplateReservation item);

    boolean remove(String code);

    List<BatchedTemplateReservation> list();
}
