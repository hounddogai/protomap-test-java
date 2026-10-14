package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.List;

/** A rule a lenient schedule summary must pass. Check returns its problems, or none. */
public interface LenientScheduleSummaryRule {
    List<String> check(LenientScheduleSummary item);
}
