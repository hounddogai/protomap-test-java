package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.text.Text;

/** A limit breach exception. Its code is unique within a tenant. */
public final class LimitBreachException {
    private final String code;
    private final String name;
    private final boolean archived;
    private final double approvalLimit;
    private final String contactEmail;
    private LimitBreachExceptionStatus status;

    public LimitBreachException(
            String code,
            String name,
            boolean archived,
            double approvalLimit,
            String contactEmail,
            LimitBreachExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.approvalLimit = approvalLimit;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public LimitBreachExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachExceptionStatus status) {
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

    public boolean canMoveTo(LimitBreachExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LimitBreachExceptionStatus.DRAINING;
            }
            case READY -> {
                return next == LimitBreachExceptionStatus.DRAINING || next == LimitBreachExceptionStatus.STOPPED;
            }
            case DRAINING -> {
                return next == LimitBreachExceptionStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public LimitBreachException copy() {
        return new LimitBreachException(code, name, archived, approvalLimit, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
