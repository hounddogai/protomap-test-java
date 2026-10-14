package com.acme.finance.credit.covenant.template;

import java.util.List;

/** A rule a manual covenant digest must pass. Check returns its problems, or none. */
public interface ManualCovenantDigestRule {
    List<String> check(ManualCovenantDigest item);
}
