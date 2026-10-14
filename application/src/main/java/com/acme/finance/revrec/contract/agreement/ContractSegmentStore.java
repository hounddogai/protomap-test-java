package com.acme.finance.revrec.contract.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps contract segments by code. */
public interface ContractSegmentStore {
    Optional<ContractSegment> find(String code);

    void save(ContractSegment item);

    boolean remove(String code);

    List<ContractSegment> list();
}
