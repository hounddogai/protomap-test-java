package com.acme.finance.leasing.rightofuse.metric;

/** One step of the right of use agreement calculation. */
public interface RightOfUseAgreementModifier {
    String describe();

    double adjust(RightOfUseAgreement item, double value);
}
