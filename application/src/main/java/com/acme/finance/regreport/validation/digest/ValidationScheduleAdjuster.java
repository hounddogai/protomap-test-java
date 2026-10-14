package com.acme.finance.regreport.validation.digest;

/** One step of the validation schedule calculation. */
public interface ValidationScheduleAdjuster {
    String describe();

    double adjust(ValidationSchedule item, double value);
}
