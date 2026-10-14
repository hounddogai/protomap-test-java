package com.acme.finance.fpna.driver.window;

public final class DriverExceptions {
    private DriverExceptions() {}

    /** Starts a driver exception in status planned. */
    public static DriverException newDriverException(String code, String name) {
        return new DriverException(code, name, 0.0, "", "", DriverExceptionStatus.PLANNED);
    }
}
