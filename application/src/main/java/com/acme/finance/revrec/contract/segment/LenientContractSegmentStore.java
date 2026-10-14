package com.acme.finance.revrec.contract.segment;

import java.util.List;
import java.util.Optional;

/** Keeps lenient contract segments by code. */
public interface LenientContractSegmentStore {
    Optional<LenientContractSegment> find(String code);

    void save(LenientContractSegment item);

    boolean remove(String code);

    List<LenientContractSegment> list();
}
