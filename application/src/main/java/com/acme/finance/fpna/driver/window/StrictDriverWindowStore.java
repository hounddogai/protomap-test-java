package com.acme.finance.fpna.driver.window;

import java.util.List;
import java.util.Optional;

/** Keeps strict driver windows by code. */
public interface StrictDriverWindowStore {
    Optional<StrictDriverWindow> find(String code);

    void save(StrictDriverWindow item);

    boolean remove(String code);

    List<StrictDriverWindow> list();
}
