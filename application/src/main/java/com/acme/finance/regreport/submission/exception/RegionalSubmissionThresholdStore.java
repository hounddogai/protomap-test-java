package com.acme.finance.regreport.submission.exception;

import java.util.List;
import java.util.Optional;

/** Keeps regional submission thresholds by code. */
public interface RegionalSubmissionThresholdStore {
    Optional<RegionalSubmissionThreshold> find(String code);

    void save(RegionalSubmissionThreshold item);

    boolean remove(String code);

    List<RegionalSubmissionThreshold> list();
}
