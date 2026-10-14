package com.acme.finance.revrec.contract.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive contract segments by code. */
public interface AdaptiveContractSegmentStore {
    Optional<AdaptiveContractSegment> find(String code);

    void save(AdaptiveContractSegment item);

    boolean remove(String code);

    List<AdaptiveContractSegment> list();
}
