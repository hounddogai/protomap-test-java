package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;
import java.util.Optional;

/** Keeps right of use scores by code. */
public interface RightOfUseScoreStore {
    Optional<RightOfUseScore> find(String code);

    void save(RightOfUseScore item);

    boolean remove(String code);

    List<RightOfUseScore> list();
}
