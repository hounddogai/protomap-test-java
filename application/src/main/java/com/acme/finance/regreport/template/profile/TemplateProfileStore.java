package com.acme.finance.regreport.template.profile;

import java.util.List;
import java.util.Optional;

/** Keeps template profiles by code. */
public interface TemplateProfileStore {
    Optional<TemplateProfile> find(String code);

    void save(TemplateProfile item);

    boolean remove(String code);

    List<TemplateProfile> list();
}
