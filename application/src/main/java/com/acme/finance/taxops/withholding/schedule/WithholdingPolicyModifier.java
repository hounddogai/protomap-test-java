package com.acme.finance.taxops.withholding.schedule;

/** One step of the withholding policy calculation. */
public interface WithholdingPolicyModifier {
    String describe();

    double adjust(WithholdingPolicy item, double value);
}
