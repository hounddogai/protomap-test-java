package com.acme.finance.fpna.driver.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps rolling driver requests by code. */
public interface RollingDriverRequestStore {
    Optional<RollingDriverRequest> find(String code);

    void save(RollingDriverRequest item);

    boolean remove(String code);

    List<RollingDriverRequest> list();
}
