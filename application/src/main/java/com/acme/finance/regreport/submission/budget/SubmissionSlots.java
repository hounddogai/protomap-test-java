package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;

public final class SubmissionSlots {
    private SubmissionSlots() {}

    /** Starts a submission slot in status planned. */
    public static SubmissionSlot newSubmissionSlot(String code, String name) {
        return new SubmissionSlot(code, name, "", "", "", 0, false, new ArrayList<>(), SubmissionSlotStatus.PLANNED);
    }
}
