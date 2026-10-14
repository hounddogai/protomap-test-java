package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps right of use rules by code. */
public interface RightOfUseRuleStore {
    Optional<RightOfUseRule> find(String code);

    void save(RightOfUseRule item);

    boolean remove(String code);

    List<RightOfUseRule> list();
}
