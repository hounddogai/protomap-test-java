package com.acme.finance.credit.creditline.segment;

/** One step of the regional credit line slot calculation. */
public interface RegionalCreditLineSlotModifier {
    String describe();

    double adjust(RegionalCreditLineSlot item, double value);
}
