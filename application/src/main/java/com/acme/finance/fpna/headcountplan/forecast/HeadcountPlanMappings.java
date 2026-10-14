package com.acme.finance.fpna.headcountplan.forecast;

public final class HeadcountPlanMappings {
    private HeadcountPlanMappings() {}

    /** Starts a headcount plan mapping in status requested. */
    public static HeadcountPlanMapping newHeadcountPlanMapping(String code, String name) {
        return new HeadcountPlanMapping(code, name, 0.0, 0, 0.0, 0.0, HeadcountPlanMappingStatus.REQUESTED);
    }
}
