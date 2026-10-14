package com.acme.finance.revrec.standaloneprice.preference;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price preferences by code. */
public interface StandalonePricePreferenceStore {
    Optional<StandalonePricePreference> find(String code);

    void save(StandalonePricePreference item);

    boolean remove(String code);

    List<StandalonePricePreference> list();
}
