package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;

/** A consolidation draft. Its code is unique within a tenant. */
public final class ConsolidationDraft {
    private final String code;
    private final String label;
    private final double rate;
    private final String glAccount;
    private final double ratio;
    private final String entityCode;
    private final boolean active;
    private final String title;
    private ConsolidationDraftStatus status;

    public ConsolidationDraft(
            String code,
            String label,
            double rate,
            String glAccount,
            double ratio,
            String entityCode,
            boolean active,
            String title,
            ConsolidationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.glAccount = glAccount;
        this.ratio = ratio;
        this.entityCode = entityCode;
        this.active = active;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getRatio() {
        return ratio;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isActive() {
        return active;
    }

    public String getTitle() {
        return title;
    }

    public ConsolidationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round((rate + ratio) * 100.0) / 100.0;
    }

    public ConsolidationDraft copy() {
        return new ConsolidationDraft(code, label, rate, glAccount, ratio, entityCode, active, title, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
