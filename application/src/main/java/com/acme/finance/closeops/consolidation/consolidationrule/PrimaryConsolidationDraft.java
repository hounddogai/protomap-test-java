package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;

/** One primary consolidation draft, with what the planners need to act on it. */
public final class PrimaryConsolidationDraft {
    private String code;
    private String label;
    private String reviewer;
    private final int retries;
    private String fiscalPeriod;
    private int tenorDays;
    private final String description;
    private final String contactEmail;
    private PrimaryConsolidationDraftStatus status;

    public PrimaryConsolidationDraft(
            String code,
            String label,
            String reviewer,
            int retries,
            String fiscalPeriod,
            int tenorDays,
            String description,
            String contactEmail,
            PrimaryConsolidationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.retries = retries;
        this.fiscalPeriod = fiscalPeriod;
        this.tenorDays = tenorDays;
        this.description = description;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getRetries() {
        return retries;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getDescription() {
        return description;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public PrimaryConsolidationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryConsolidationDraftStatus status) {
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

    public boolean canMoveTo(PrimaryConsolidationDraftStatus next) {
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
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PrimaryConsolidationDraftStatus.DRAINING || next == PrimaryConsolidationDraftStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryConsolidationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary consolidation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round(((double) tenorDays - (double) retries) * 100.0) / 100.0;
    }

    public PrimaryConsolidationDraft copy() {
        return new PrimaryConsolidationDraft(
                code,
                label,
                reviewer,
                retries,
                fiscalPeriod,
                tenorDays,
                description,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
