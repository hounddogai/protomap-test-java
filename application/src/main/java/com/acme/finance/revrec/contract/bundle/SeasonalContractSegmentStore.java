package com.acme.finance.revrec.contract.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal contract segments by code. */
public interface SeasonalContractSegmentStore {
    Optional<SeasonalContractSegment> find(String code);

    void save(SeasonalContractSegment item);

    boolean remove(String code);

    List<SeasonalContractSegment> list();
}
