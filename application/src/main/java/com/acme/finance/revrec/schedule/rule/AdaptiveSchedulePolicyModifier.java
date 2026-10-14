package com.acme.finance.revrec.schedule.rule;

/** One step of the adaptive schedule policy calculation. */
public interface AdaptiveSchedulePolicyModifier {
    String describe();

    double adjust(AdaptiveSchedulePolicy item, double value);
}
