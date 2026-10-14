package com.acme.finance.fpna.driver.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps driver claims by code. */
public interface DriverClaimStore {
    Optional<DriverClaim> find(String code);

    void save(DriverClaim item);

    boolean remove(String code);

    List<DriverClaim> list();
}
