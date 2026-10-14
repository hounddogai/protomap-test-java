package com.acme.finance.leasing.lease.rollup;

public final class LeaseDigests {
    private LeaseDigests() {}

    /** Starts a lease digest in status planned. */
    public static LeaseDigest newLeaseDigest(String code, String name) {
        return new LeaseDigest(code, name, 0, 0.0, "", "", 0.0, LeaseDigestStatus.PLANNED);
    }
}
