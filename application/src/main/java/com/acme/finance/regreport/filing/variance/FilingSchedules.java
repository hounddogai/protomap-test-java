package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.HashMap;

public final class FilingSchedules {
    private FilingSchedules() {}

    /** Starts a filing schedule in status planned. */
    public static FilingSchedule newFilingSchedule(String code, String title) {
        return new FilingSchedule(code, title, new HashMap<>(), new ArrayList<>(), "", 0, FilingScheduleStatus.PLANNED);
    }
}
