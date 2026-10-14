package com.acme.finance.regreport.statutoryreturn.estimate;

/** One step of the statutory return schedule calculation. */
public interface StatutoryReturnScheduleModifier {
    String describe();

    double adjust(StatutoryReturnSchedule item, double value);
}
