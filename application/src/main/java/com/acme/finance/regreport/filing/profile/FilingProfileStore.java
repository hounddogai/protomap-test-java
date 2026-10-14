package com.acme.finance.regreport.filing.profile;

import java.util.List;
import java.util.Optional;

/** Keeps filing profiles by code. */
public interface FilingProfileStore {
    Optional<FilingProfile> find(String code);

    void save(FilingProfile item);

    boolean remove(String code);

    List<FilingProfile> list();
}
