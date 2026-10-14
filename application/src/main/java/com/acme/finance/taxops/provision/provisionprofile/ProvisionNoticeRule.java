package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;

/** A rule a provision notice must pass. Check returns its problems, or none. */
public interface ProvisionNoticeRule {
    List<String> check(ProvisionNotice item);
}
