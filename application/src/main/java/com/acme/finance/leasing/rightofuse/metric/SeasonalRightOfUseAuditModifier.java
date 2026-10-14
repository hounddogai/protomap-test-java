package com.acme.finance.leasing.rightofuse.metric;

/** One step of the seasonal right of use audit calculation. */
public interface SeasonalRightOfUseAuditModifier {
    String describe();

    double adjust(SeasonalRightOfUseAudit item, double value);
}
