package com.acme.finance.regreport.statutoryreturn.request;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal statutory return requests by code. */
public interface SeasonalStatutoryReturnRequestStore {
    Optional<SeasonalStatutoryReturnRequest> find(String code);

    void save(SeasonalStatutoryReturnRequest item);

    boolean remove(String code);

    List<SeasonalStatutoryReturnRequest> list();
}
