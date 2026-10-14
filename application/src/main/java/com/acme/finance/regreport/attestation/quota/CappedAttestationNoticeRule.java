package com.acme.finance.regreport.attestation.quota;

import java.util.List;

/** A rule a capped attestation notice must pass. Check returns its problems, or none. */
public interface CappedAttestationNoticeRule {
    List<String> check(CappedAttestationNotice item);
}
