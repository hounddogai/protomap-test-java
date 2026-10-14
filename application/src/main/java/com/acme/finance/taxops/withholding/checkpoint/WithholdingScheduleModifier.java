package com.acme.finance.taxops.withholding.checkpoint;

/** One step of the withholding schedule calculation. */
public interface WithholdingScheduleModifier {
    String describe();

    double adjust(WithholdingSchedule item, double value);
}
