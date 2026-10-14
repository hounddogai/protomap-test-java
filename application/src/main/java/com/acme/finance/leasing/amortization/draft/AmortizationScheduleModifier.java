package com.acme.finance.leasing.amortization.draft;

/** One step of the amortization schedule calculation. */
public interface AmortizationScheduleModifier {
    String describe();

    double adjust(AmortizationSchedule item, double value);
}
