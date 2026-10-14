package com.acme.finance.closeops.journal.target;

import java.util.HashMap;

public final class JournalTargets {
    private JournalTargets() {}

    /** Starts a journal target in status planned. */
    public static JournalTarget newJournalTarget(String code, String name) {
        return new JournalTarget(code, name, 0, 0, "", 0, 0.0, 0, 0, "", new HashMap<>(), JournalTargetStatus.PLANNED);
    }
}
