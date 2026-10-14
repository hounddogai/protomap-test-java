package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;

/** A rule a tax lot schedule must pass. Check returns its problems, or none. */
public interface TaxLotScheduleRule {
    List<String> check(TaxLotSchedule item);
}
