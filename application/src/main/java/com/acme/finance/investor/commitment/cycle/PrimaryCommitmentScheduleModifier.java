package com.acme.finance.investor.commitment.cycle;

/** One step of the primary commitment schedule calculation. */
public interface PrimaryCommitmentScheduleModifier {
    String describe();

    double adjust(PrimaryCommitmentSchedule item, double value);
}
