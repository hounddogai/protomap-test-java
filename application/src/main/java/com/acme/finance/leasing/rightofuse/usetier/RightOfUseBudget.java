package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;

/** A right of use budget as the right of use team keeps it. */
public final class RightOfUseBudget {
    private String code;
    private String title;
    private final int durationMinutes;
    private final boolean approved;
    private final boolean archived;
    private RightOfUseBudgetStatus status;

    public RightOfUseBudget(
            String code,
            String title,
            int durationMinutes,
            boolean approved,
            boolean archived,
            RightOfUseBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.approved = approved;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isArchived() {
        return archived;
    }

    public RightOfUseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseBudgetStatus status) {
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

    public boolean canMoveTo(RightOfUseBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RightOfUseBudgetStatus.PUBLISHED || next == RightOfUseBudgetStatus.RETIRED;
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

    public void moveTo(RightOfUseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public RightOfUseBudget copy() {
        return new RightOfUseBudget(code, title, durationMinutes, approved, archived, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
