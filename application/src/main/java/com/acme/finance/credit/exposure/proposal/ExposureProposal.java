package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.text.Text;

/** A exposure proposal. Its code is unique within a tenant. */
public final class ExposureProposal {
    private final String code;
    private final String label;
    private final int retries;
    private final String segment;
    private final String locale;
    private ExposureProposalStatus status;

    public ExposureProposal(
            String code,
            String label,
            int retries,
            String segment,
            String locale,
            ExposureProposalStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.segment = segment;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public String getSegment() {
        return segment;
    }

    public String getLocale() {
        return locale;
    }

    public ExposureProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureProposalStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ExposureProposalStatus.READY || next == ExposureProposalStatus.DRAINING;
            }
            case READY -> {
                return next == ExposureProposalStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ExposureProposalStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ExposureProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public ExposureProposal copy() {
        return new ExposureProposal(code, label, retries, segment, locale, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
