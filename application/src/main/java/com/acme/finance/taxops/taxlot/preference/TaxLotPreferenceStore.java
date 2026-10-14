package com.acme.finance.taxops.taxlot.preference;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot preferences by code. */
public interface TaxLotPreferenceStore {
    Optional<TaxLotPreference> find(String code);

    void save(TaxLotPreference item);

    boolean remove(String code);

    List<TaxLotPreference> list();
}
