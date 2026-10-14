package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;

/** A rule a standalone price schedule must pass. Check returns its problems, or none. */
public interface StandalonePriceScheduleRule {
    List<String> check(StandalonePriceSchedule item);
}
