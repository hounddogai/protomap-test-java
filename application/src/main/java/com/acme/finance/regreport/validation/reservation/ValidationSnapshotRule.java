package com.acme.finance.regreport.validation.reservation;

import java.util.List;

/** A rule a validation snapshot must pass. Check returns its problems, or none. */
public interface ValidationSnapshotRule {
    List<String> check(ValidationSnapshot item);
}
