package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;

public final class SubmissionSchedules {
    private SubmissionSchedules() {}

    /** Starts a submission schedule in status planned. */
    public static SubmissionSchedule newSubmissionSchedule(String code, String label) {
        return new SubmissionSchedule(code, label, 0.0, 0.0, new ArrayList<>(), SubmissionScheduleStatus.PLANNED);
    }
}
