package com.acme.finance.fpna.driver.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps strict driver exceptions by code. */
public interface StrictDriverExceptionStore {
    Optional<StrictDriverException> find(String code);

    void save(StrictDriverException item);

    boolean remove(String code);

    List<StrictDriverException> list();
}
