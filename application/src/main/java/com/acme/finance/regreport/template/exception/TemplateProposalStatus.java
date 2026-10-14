package com.acme.finance.regreport.template.exception;

/** Where a template proposal is in its life cycle. */
public enum TemplateProposalStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TemplateProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
