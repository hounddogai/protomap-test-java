package com.acme.finance.fpna.driver.driveragreement;

import java.util.List;

/** A rule a capped driver agreement must pass. Check returns its problems, or none. */
public interface CappedDriverAgreementRule {
    List<String> check(CappedDriverAgreement item);
}
