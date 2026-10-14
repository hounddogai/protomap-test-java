package com.acme.finance.taxops.provision.schedule;

import java.util.List;

/** A rule a provision agreement must pass. Check returns its problems, or none. */
public interface ProvisionAgreementRule {
    List<String> check(ProvisionAgreement item);
}
