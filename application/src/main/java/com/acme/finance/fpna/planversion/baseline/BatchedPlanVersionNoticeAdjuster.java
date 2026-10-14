package com.acme.finance.fpna.planversion.baseline;

/** One step of the batched plan version notice calculation. */
public interface BatchedPlanVersionNoticeAdjuster {
    String describe();

    double adjust(BatchedPlanVersionNotice item, double value);
}
