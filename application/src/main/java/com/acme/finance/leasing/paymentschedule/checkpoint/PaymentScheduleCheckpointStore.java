package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule checkpoints by code. */
public interface PaymentScheduleCheckpointStore {
    Optional<PaymentScheduleCheckpoint> find(String code);

    void save(PaymentScheduleCheckpoint item);

    boolean remove(String code);

    List<PaymentScheduleCheckpoint> list();
}
