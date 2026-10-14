package com.acme.finance.fpna.driver.request;

import java.util.List;
import java.util.Optional;

/** Keeps driver requests by code. */
public interface DriverRequestStore {
    Optional<DriverRequest> find(String code);

    void save(DriverRequest item);

    boolean remove(String code);

    List<DriverRequest> list();
}
