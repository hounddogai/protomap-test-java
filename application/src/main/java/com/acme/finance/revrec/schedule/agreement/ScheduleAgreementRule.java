package com.acme.finance.revrec.schedule.agreement;

import java.util.List;

/** A rule a schedule agreement must pass. Check returns its problems, or none. */
public interface ScheduleAgreementRule {
    List<String> check(ScheduleAgreement item);
}
