package com.acme.finance.regreport.filing.quota;

/** One step of the filing group calculation. */
public interface FilingGroupFactor {
    String describe();

    double adjust(FilingGroup item, double value);
}
