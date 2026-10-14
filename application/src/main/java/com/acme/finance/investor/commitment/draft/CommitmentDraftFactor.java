package com.acme.finance.investor.commitment.draft;

/** One step of the commitment draft calculation. */
public interface CommitmentDraftFactor {
    String describe();

    double adjust(CommitmentDraft item, double value);
}
