package com.acme.finance.regreport.filing.template;

import java.util.List;
import java.util.Optional;

/** Keeps filing segments by code. */
public interface FilingSegmentStore {
    Optional<FilingSegment> find(String code);

    void save(FilingSegment item);

    boolean remove(String code);

    List<FilingSegment> list();
}
