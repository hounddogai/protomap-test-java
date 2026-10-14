package com.acme.finance.credit.covenant.mapping;

/** One step of the covenant score calculation. */
public interface CovenantScoreModifier {
    String describe();

    double adjust(CovenantScore item, double value);
}
