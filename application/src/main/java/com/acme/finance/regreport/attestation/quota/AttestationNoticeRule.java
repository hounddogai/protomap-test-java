package com.acme.finance.regreport.attestation.quota;

import java.util.List;

/** A rule a attestation notice must pass. Check returns its problems, or none. */
public interface AttestationNoticeRule {
    List<String> check(AttestationNotice item);
}
