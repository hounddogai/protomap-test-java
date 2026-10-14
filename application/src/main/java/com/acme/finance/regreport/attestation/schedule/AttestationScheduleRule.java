package com.acme.finance.regreport.attestation.schedule;

import java.util.List;

/** A rule a attestation schedule must pass. Check returns its problems, or none. */
public interface AttestationScheduleRule {
    List<String> check(AttestationSchedule item);
}
