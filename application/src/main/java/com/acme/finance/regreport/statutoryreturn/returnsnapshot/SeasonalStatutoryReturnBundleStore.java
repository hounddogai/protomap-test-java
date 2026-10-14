package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal statutory return bundles by code. */
public interface SeasonalStatutoryReturnBundleStore {
    Optional<SeasonalStatutoryReturnBundle> find(String code);

    void save(SeasonalStatutoryReturnBundle item);

    boolean remove(String code);

    List<SeasonalStatutoryReturnBundle> list();
}
