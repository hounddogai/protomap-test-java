package com.acme.finance.fpna.driver.agreement;

import java.util.List;

/** A rule a driver agreement must pass. Check returns its problems, or none. */
public interface DriverAgreementRule {
    List<String> check(DriverAgreement item);
}
