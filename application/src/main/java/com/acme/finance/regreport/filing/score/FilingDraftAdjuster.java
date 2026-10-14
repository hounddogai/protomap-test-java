package com.acme.finance.regreport.filing.score;

/** One step of the filing draft calculation. */
public interface FilingDraftAdjuster {
    String describe();

    double adjust(FilingDraft item, double value);
}
