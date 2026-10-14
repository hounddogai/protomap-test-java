package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps batched payment schedule manifests by code. */
public interface BatchedPaymentScheduleManifestStore {
    Optional<BatchedPaymentScheduleManifest> find(String code);

    void save(BatchedPaymentScheduleManifest item);

    boolean remove(String code);

    List<BatchedPaymentScheduleManifest> list();
}
