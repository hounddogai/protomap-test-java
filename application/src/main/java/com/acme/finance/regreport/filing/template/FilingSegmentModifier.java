package com.acme.finance.regreport.filing.template;

/** One step of the filing segment calculation. */
public interface FilingSegmentModifier {
    String describe();

    double adjust(FilingSegment item, double value);
}
