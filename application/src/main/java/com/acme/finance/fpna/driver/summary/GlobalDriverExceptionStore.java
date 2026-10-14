package com.acme.finance.fpna.driver.summary;

import java.util.List;
import java.util.Optional;

/** Keeps global driver exceptions by code. */
public interface GlobalDriverExceptionStore {
    Optional<GlobalDriverException> find(String code);

    void save(GlobalDriverException item);

    boolean remove(String code);

    List<GlobalDriverException> list();
}
