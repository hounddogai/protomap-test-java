package com.acme.finance.fpna.planversion.request;

public final class PlanVersionRequests {
    private PlanVersionRequests() {}

    /** Starts a plan version request in status planned. */
    public static PlanVersionRequest newPlanVersionRequest(String code, String title) {
        return new PlanVersionRequest(code, title, "", 0.0, 0, 0.0, 0.0, 0, 0.0, 0, PlanVersionRequestStatus.PLANNED);
    }
}
