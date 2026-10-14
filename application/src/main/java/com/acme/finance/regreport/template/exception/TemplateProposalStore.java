package com.acme.finance.regreport.template.exception;

import java.util.List;
import java.util.Optional;

/** Keeps template proposals by code. */
public interface TemplateProposalStore {
    Optional<TemplateProposal> find(String code);

    void save(TemplateProposal item);

    boolean remove(String code);

    List<TemplateProposal> list();
}
