package com.acme.finance.fpna.allocation.checkpoint;

public final class LegacyAllocationRecords {
    private LegacyAllocationRecords() {}

    /** Starts a legacy allocation record in status planned. */
    public static LegacyAllocationRecord newLegacyAllocationRecord(String code, String label) {
        return new LegacyAllocationRecord(code, label, "", false, 0, 0, LegacyAllocationRecordStatus.PLANNED);
    }
}
