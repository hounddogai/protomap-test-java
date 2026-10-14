package com.acme.finance.regreport.template.notice;

import java.util.List;
import java.util.Optional;

/** Keeps template notices by code. */
public interface TemplateNoticeStore {
    Optional<TemplateNotice> find(String code);

    void save(TemplateNotice item);

    boolean remove(String code);

    List<TemplateNotice> list();
}
