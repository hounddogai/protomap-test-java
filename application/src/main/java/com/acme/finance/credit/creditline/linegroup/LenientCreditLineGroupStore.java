package com.acme.finance.credit.creditline.linegroup;

import java.util.List;
import java.util.Optional;

/** Keeps lenient credit line groups by code. */
public interface LenientCreditLineGroupStore {
    Optional<LenientCreditLineGroup> find(String code);

    void save(LenientCreditLineGroup item);

    boolean remove(String code);

    List<LenientCreditLineGroup> list();
}
