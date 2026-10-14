package com.acme.finance.taxops.provision.request;

import java.util.List;

/** A rule a fallback provision record must pass. Check returns its problems, or none. */
public interface FallbackProvisionRecordRule {
    List<String> check(FallbackProvisionRecord item);
}
