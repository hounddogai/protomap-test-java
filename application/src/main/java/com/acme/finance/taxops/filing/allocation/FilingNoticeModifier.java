package com.acme.finance.taxops.filing.allocation;

/** One step of the filing notice calculation. */
public interface FilingNoticeModifier {
    String describe();

    double adjust(FilingNotice item, double value);
}
