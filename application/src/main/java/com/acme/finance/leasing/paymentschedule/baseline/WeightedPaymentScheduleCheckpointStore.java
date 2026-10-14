package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps weighted payment schedule checkpoints by code. */
public interface WeightedPaymentScheduleCheckpointStore {
    Optional<WeightedPaymentScheduleCheckpoint> find(String code);

    void save(WeightedPaymentScheduleCheckpoint item);

    boolean remove(String code);

    List<WeightedPaymentScheduleCheckpoint> list();
}
