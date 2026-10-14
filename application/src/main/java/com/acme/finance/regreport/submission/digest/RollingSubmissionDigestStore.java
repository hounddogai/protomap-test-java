package com.acme.finance.regreport.submission.digest;

import java.util.List;
import java.util.Optional;

/** Keeps rolling submission digests by code. */
public interface RollingSubmissionDigestStore {
    Optional<RollingSubmissionDigest> find(String code);

    void save(RollingSubmissionDigest item);

    boolean remove(String code);

    List<RollingSubmissionDigest> list();
}
