package com.acme.finance.taxops.provision.recorditem;

import java.util.List;

/** A rule a provision record must pass. Check returns its problems, or none. */
public interface ProvisionRecordRule {
    List<String> check(ProvisionRecord item);
}
