package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.text.Text;

/** A regional provision exception. Its code is unique within a tenant. */
public final class RegionalProvisionException {
    private String code;
    private final String label;
    private int valueDate;
    private final double budget;
    private final int priority;
    private final String contactEmail;
    private String reviewer;
    private RegionalProvisionExceptionStatus status;

    public RegionalProvisionException(
            String code,
            String label,
            int valueDate,
            double budget,
            int priority,
            String contactEmail,
            String reviewer,
            RegionalProvisionExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.budget = budget;
        this.priority = priority;
        this.contactEmail = contactEmail;
        this.reviewer = reviewer;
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

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getBudget() {
        return budget;
    }

    public int getPriority() {
        return priority;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public RegionalProvisionExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalProvisionExceptionStatus status) {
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

    public boolean canMoveTo(RegionalProvisionExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RegionalProvisionExceptionStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == RegionalProvisionExceptionStatus.SUSPENDED || next == RegionalProvisionExceptionStatus.CLOSED;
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

    public void moveTo(RegionalProvisionExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional provision exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) valueDate + budget) * 100.0) / 100.0;
    }

    public RegionalProvisionException copy() {
        return new RegionalProvisionException(code, label, valueDate, budget, priority, contactEmail, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
