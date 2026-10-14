package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;
import java.util.Optional;

/** Keeps right of use digests by code. */
public interface RightOfUseDigestStore {
    Optional<RightOfUseDigest> find(String code);

    void save(RightOfUseDigest item);

    boolean remove(String code);

    List<RightOfUseDigest> list();
}
