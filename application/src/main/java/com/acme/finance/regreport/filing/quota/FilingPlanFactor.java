package com.acme.finance.regreport.filing.quota;

/** One step of the filing plan calculation. */
public interface FilingPlanFactor {
    String describe();

    double adjust(FilingPlan item, double value);
}
