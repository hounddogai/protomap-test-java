package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled allocation exception and its current status. */
public final class ScheduledAllocationException {
    private final String code;
    private final String title;
    private final String ownerId;
    private final String glAccount;
    private final double ceiling;
    private final boolean approved;
    private ScheduledAllocationExceptionStatus status;

    public ScheduledAllocationException(
            String code,
            String title,
            String ownerId,
            String glAccount,
            double ceiling,
            boolean approved,
            ScheduledAllocationExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.glAccount = glAccount;
        this.ceiling = ceiling;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isApproved() {
        return approved;
    }

    public ScheduledAllocationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAllocationExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledAllocationExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduledAllocationExceptionStatus.PUBLISHED || next == ScheduledAllocationExceptionStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledAllocationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled allocation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return ceiling;
    }

    public ScheduledAllocationException copy() {
        return new ScheduledAllocationException(code, title, ownerId, glAccount, ceiling, approved, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
