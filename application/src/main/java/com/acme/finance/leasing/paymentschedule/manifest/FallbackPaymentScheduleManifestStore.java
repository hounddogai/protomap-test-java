package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps fallback payment schedule manifests by code. */
public interface FallbackPaymentScheduleManifestStore {
    Optional<FallbackPaymentScheduleManifest> find(String code);

    void save(FallbackPaymentScheduleManifest item);

    boolean remove(String code);

    List<FallbackPaymentScheduleManifest> list();
}
