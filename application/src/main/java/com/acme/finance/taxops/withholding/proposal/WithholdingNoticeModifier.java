package com.acme.finance.taxops.withholding.proposal;

/** One step of the withholding notice calculation. */
public interface WithholdingNoticeModifier {
    String describe();

    double adjust(WithholdingNotice item, double value);
}
