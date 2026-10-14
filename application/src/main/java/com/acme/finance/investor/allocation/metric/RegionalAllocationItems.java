package com.acme.finance.investor.allocation.metric;

public final class RegionalAllocationItems {
    private RegionalAllocationItems() {}

    /** Starts a regional allocation item in status planned. */
    public static RegionalAllocationItem newRegionalAllocationItem(String code, String name) {
        return new RegionalAllocationItem(
                code,
                name,
                0,
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                RegionalAllocationItemStatus.PLANNED);
    }
}
