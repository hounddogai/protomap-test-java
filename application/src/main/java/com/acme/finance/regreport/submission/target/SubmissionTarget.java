package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.text.Text;

/** A submission target as the submission team keeps it. */
public final class SubmissionTarget {
    private String code;
    private String label;
    private String ledgerCode;
    private int valueDate;
    private final int retries;
    private SubmissionTargetStatus status;

    public SubmissionTarget(
            String code,
            String label,
            String ledgerCode,
            int valueDate,
            int retries,
            SubmissionTargetStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.valueDate = valueDate;
        this.retries = retries;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getRetries() {
        return retries;
    }

    public SubmissionTargetStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SubmissionTargetStatus.ACTIVE || next == SubmissionTargetStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round((double) valueDate * (double) retries * 100.0) / 100.0;
    }

    public SubmissionTarget copy() {
        return new SubmissionTarget(code, label, ledgerCode, valueDate, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
