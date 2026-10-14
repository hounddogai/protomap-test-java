package com.acme.finance.regreport.template.templatenotice;

import java.util.List;
import java.util.Optional;

/** Keeps primary template notices by code. */
public interface PrimaryTemplateNoticeStore {
    Optional<PrimaryTemplateNotice> find(String code);

    void save(PrimaryTemplateNotice item);

    boolean remove(String code);

    List<PrimaryTemplateNotice> list();
}
