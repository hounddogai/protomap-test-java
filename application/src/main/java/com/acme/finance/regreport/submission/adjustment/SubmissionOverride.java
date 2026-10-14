package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.text.Text;

/** A submission override as the submission team keeps it. */
public final class SubmissionOverride {
    private String code;
    private String label;
    private final double budget;
    private int retries;
    private String entityCode;
    private SubmissionOverrideStatus status;

    public SubmissionOverride(
            String code,
            String label,
            double budget,
            int retries,
            String entityCode,
            SubmissionOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.retries = retries;
        this.entityCode = entityCode;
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

    public double getBudget() {
        return budget;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public SubmissionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionOverrideStatus status) {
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

    public boolean canMoveTo(SubmissionOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SubmissionOverrideStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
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

    public void moveTo(SubmissionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round((double) retries * budget * 100.0) / 100.0;
    }

    public SubmissionOverride copy() {
        return new SubmissionOverride(code, label, budget, retries, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
