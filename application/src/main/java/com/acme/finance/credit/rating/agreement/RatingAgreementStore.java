package com.acme.finance.credit.rating.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps rating agreements by code. */
public interface RatingAgreementStore {
    Optional<RatingAgreement> find(String code);

    void save(RatingAgreement item);

    boolean remove(String code);

    List<RatingAgreement> list();
}
