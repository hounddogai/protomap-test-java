package com.acme.finance.regreport.filing.baseline;

/** One step of the fallback filing schedule calculation. */
public interface FallbackFilingScheduleModifier {
    String describe();

    double adjust(FallbackFilingSchedule item, double value);
}
