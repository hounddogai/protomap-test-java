package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps default deferral segments by code. */
public interface DefaultDeferralSegmentStore {
    Optional<DefaultDeferralSegment> find(String code);

    void save(DefaultDeferralSegment item);

    boolean remove(String code);

    List<DefaultDeferralSegment> list();
}
