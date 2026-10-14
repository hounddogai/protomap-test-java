package com.acme.finance.regreport.submission.digest;

import java.util.List;
import java.util.Optional;

/** Keeps submission digests by code. */
public interface SubmissionDigestStore {
    Optional<SubmissionDigest> find(String code);

    void save(SubmissionDigest item);

    boolean remove(String code);

    List<SubmissionDigest> list();
}
