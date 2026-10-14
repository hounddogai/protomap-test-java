package com.acme.finance.taxops.provision.digest;

import java.util.List;

/** A rule a provision snapshot must pass. Check returns its problems, or none. */
public interface ProvisionSnapshotRule {
    List<String> check(ProvisionSnapshot item);
}
