package com.acme.finance.regreport.filing.reservation;

import java.util.List;

/** A rule a filing milestone must pass. Check returns its problems, or none. */
public interface FilingMilestoneRule {
    List<String> check(FilingMilestone item);
}
