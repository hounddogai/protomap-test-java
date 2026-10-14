package com.acme.finance.fpna.driver.summary;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive driver windows by code. */
public interface AdaptiveDriverWindowStore {
    Optional<AdaptiveDriverWindow> find(String code);

    void save(AdaptiveDriverWindow item);

    boolean remove(String code);

    List<AdaptiveDriverWindow> list();
}
