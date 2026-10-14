package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.List;

/** A rule a statutory return digest must pass. Check returns its problems, or none. */
public interface StatutoryReturnDigestRule {
    List<String> check(StatutoryReturnDigest item);
}
