package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal statutory return groups by code. */
public interface SeasonalStatutoryReturnGroupStore {
    Optional<SeasonalStatutoryReturnGroup> find(String code);

    void save(SeasonalStatutoryReturnGroup item);

    boolean remove(String code);

    List<SeasonalStatutoryReturnGroup> list();
}
