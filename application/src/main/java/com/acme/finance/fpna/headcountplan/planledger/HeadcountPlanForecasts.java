package com.acme.finance.fpna.headcountplan.planledger;

public final class HeadcountPlanForecasts {
    private HeadcountPlanForecasts() {}

    /** Starts a headcount plan forecast in status planned. */
    public static HeadcountPlanForecast newHeadcountPlanForecast(String code, String name) {
        return new HeadcountPlanForecast(
                code,
                name,
                0.0,
                "",
                0.0,
                "",
                0,
                0.0,
                0,
                0,
                HeadcountPlanForecastStatus.PLANNED);
    }
}
