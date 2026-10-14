package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;

/** A rule a regional attestation notice must pass. Check returns its problems, or none. */
public interface RegionalAttestationNoticeRule {
    List<String> check(RegionalAttestationNotice item);
}
