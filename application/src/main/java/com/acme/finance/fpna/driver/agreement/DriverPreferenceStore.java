package com.acme.finance.fpna.driver.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps driver preferences by code. */
public interface DriverPreferenceStore {
    Optional<DriverPreference> find(String code);

    void save(DriverPreference item);

    boolean remove(String code);

    List<DriverPreference> list();
}
