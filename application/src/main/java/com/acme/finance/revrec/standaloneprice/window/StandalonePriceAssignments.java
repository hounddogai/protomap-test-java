package com.acme.finance.revrec.standaloneprice.window;

public final class StandalonePriceAssignments {
    private StandalonePriceAssignments() {}

    /** Starts a standalone price assignment in status planned. */
    public static StandalonePriceAssignment newStandalonePriceAssignment(String code, String label) {
        return new StandalonePriceAssignment(code, label, "", 0, "", "", 0.0, StandalonePriceAssignmentStatus.PLANNED);
    }
}
