package com.acme.finance.credit.limitbreach.metric;

/** One step of the limit breach audit calculation. */
public interface LimitBreachAuditModifier {
    String describe();

    double adjust(LimitBreachAudit item, double value);
}
