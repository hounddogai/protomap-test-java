package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;

/** A rule a rolling provision agreement must pass. Check returns its problems, or none. */
public interface RollingProvisionAgreementRule {
    List<String> check(RollingProvisionAgreement item);
}
