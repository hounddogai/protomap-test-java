package com.acme.finance.fpna.driver.window;

public final class ManualDriverMetrics {
    private ManualDriverMetrics() {}

    /** Starts a manual driver metric in status planned. */
    public static ManualDriverMetric newManualDriverMetric(String code, String label) {
        return new ManualDriverMetric(code, label, "", "", 0.0, 0.0, 0.0, 0, 0, "", ManualDriverMetricStatus.PLANNED);
    }
}
