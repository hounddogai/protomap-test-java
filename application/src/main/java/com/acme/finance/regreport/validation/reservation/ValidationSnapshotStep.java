package com.acme.finance.regreport.validation.reservation;

/** One step of the validation snapshot calculation. */
public interface ValidationSnapshotStep {
    String describe();

    double adjust(ValidationSnapshot item, double value);
}
