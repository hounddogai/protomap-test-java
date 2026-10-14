package com.acme.finance.regreport.filing.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps filing windows by code. */
public interface FilingWindowStore {
    Optional<FilingWindow> find(String code);

    void save(FilingWindow item);

    boolean remove(String code);

    List<FilingWindow> list();
}
