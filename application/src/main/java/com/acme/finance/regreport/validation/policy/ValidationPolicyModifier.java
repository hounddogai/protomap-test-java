package com.acme.finance.regreport.validation.policy;

/** One step of the validation policy calculation. */
public interface ValidationPolicyModifier {
    String describe();

    double adjust(ValidationPolicy item, double value);
}
