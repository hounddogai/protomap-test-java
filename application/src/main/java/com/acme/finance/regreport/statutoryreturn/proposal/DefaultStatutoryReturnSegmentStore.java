package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps default statutory return segments by code. */
public interface DefaultStatutoryReturnSegmentStore {
    Optional<DefaultStatutoryReturnSegment> find(String code);

    void save(DefaultStatutoryReturnSegment item);

    boolean remove(String code);

    List<DefaultStatutoryReturnSegment> list();
}
