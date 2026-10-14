package com.acme.finance.regreport.template.summary;

import java.util.List;
import java.util.Optional;

/** Keeps template reservations by code. */
public interface TemplateReservationStore {
    Optional<TemplateReservation> find(String code);

    void save(TemplateReservation item);

    boolean remove(String code);

    List<TemplateReservation> list();
}
