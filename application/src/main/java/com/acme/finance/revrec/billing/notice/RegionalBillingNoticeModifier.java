package com.acme.finance.revrec.billing.notice;

/** One step of the regional billing notice calculation. */
public interface RegionalBillingNoticeModifier {
    String describe();

    double adjust(RegionalBillingNotice item, double value);
}
