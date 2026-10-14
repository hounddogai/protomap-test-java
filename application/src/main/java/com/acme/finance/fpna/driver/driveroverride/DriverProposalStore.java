package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;
import java.util.Optional;

/** Keeps driver proposals by code. */
public interface DriverProposalStore {
    Optional<DriverProposal> find(String code);

    void save(DriverProposal item);

    boolean remove(String code);

    List<DriverProposal> list();
}
