package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;

/** A rule a driver proposal must pass. Check returns its problems, or none. */
public interface DriverProposalRule {
    List<String> check(DriverProposal item);
}
