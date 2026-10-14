package com.acme.finance.revrec.contract.rollup;

/** One step of the seasonal contract allocation calculation. */
public interface SeasonalContractAllocationModifier {
    String describe();

    double adjust(SeasonalContractAllocation item, double value);
}
