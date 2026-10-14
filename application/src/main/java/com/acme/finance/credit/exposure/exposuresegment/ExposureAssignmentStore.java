package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;
import java.util.Optional;

/** Keeps exposure assignments by code. */
public interface ExposureAssignmentStore {
    Optional<ExposureAssignment> find(String code);

    void save(ExposureAssignment item);

    boolean remove(String code);

    List<ExposureAssignment> list();
}
