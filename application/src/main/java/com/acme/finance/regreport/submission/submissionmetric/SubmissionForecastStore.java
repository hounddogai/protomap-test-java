package com.acme.finance.regreport.submission.submissionmetric;

import java.util.List;
import java.util.Optional;

/** Keeps submission forecasts by code. */
public interface SubmissionForecastStore {
    Optional<SubmissionForecast> find(String code);

    void save(SubmissionForecast item);

    boolean remove(String code);

    List<SubmissionForecast> list();
}
