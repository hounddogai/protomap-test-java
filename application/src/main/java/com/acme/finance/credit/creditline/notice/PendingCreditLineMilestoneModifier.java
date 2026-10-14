package com.acme.finance.credit.creditline.notice;

/** One step of the pending credit line milestone calculation. */
public interface PendingCreditLineMilestoneModifier {
    String describe();

    double adjust(PendingCreditLineMilestone item, double value);
}
