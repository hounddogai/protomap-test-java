package com.acme.finance.fpna.driver.driveroverride;

/** One step of the driver proposal calculation. */
public interface DriverProposalModifier {
    String describe();

    double adjust(DriverProposal item, double value);
}
