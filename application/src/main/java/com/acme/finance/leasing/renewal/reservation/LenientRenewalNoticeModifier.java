package com.acme.finance.leasing.renewal.reservation;

/** One step of the lenient renewal notice calculation. */
public interface LenientRenewalNoticeModifier {
    String describe();

    double adjust(LenientRenewalNotice item, double value);
}
