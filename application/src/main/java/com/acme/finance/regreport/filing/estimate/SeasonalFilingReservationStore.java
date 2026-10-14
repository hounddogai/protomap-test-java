package com.acme.finance.regreport.filing.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal filing reservations by code. */
public interface SeasonalFilingReservationStore {
    Optional<SeasonalFilingReservation> find(String code);

    void save(SeasonalFilingReservation item);

    boolean remove(String code);

    List<SeasonalFilingReservation> list();
}
