package com.acme.finance.regreport.attestation.group;

import java.util.List;

/** A rule a strict attestation notice must pass. Check returns its problems, or none. */
public interface StrictAttestationNoticeRule {
    List<String> check(StrictAttestationNotice item);
}
