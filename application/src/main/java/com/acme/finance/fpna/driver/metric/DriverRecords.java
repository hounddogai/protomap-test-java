package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;

public final class DriverRecords {
    private DriverRecords() {}

    /** Starts a driver record in status draft. */
    public static DriverRecord newDriverRecord(String code, String name) {
        return new DriverRecord(code, name, "", 0, 0.0, "", "", "", new ArrayList<>(), 0.0, DriverRecordStatus.DRAFT);
    }
}
