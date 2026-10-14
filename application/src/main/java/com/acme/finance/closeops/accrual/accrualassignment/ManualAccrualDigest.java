package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.text.Text;

/** One manual accrual digest, with what the planners need to act on it. */
public final class ManualAccrualDigest {
    private String code;
    private String name;
    private final int retries;
    private final String reviewer;
    private final int limit;
    private String description;
    private final String notes;
    private ManualAccrualDigestStatus status;

    public ManualAccrualDigest(
            String code,
            String name,
            int retries,
            String reviewer,
            int limit,
            String description,
            String notes,
            ManualAccrualDigestStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.reviewer = reviewer;
        this.limit = limit;
        this.description = description;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getLimit() {
        return limit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNotes() {
        return notes;
    }

    public ManualAccrualDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAccrualDigestStatus status) {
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

    public boolean canMoveTo(ManualAccrualDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ManualAccrualDigestStatus.DRAINING || next == ManualAccrualDigestStatus.STOPPED;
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

    public void moveTo(ManualAccrualDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual accrual digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual accrual digest", code);
    }

    public double projectedVolume() {
        return Math.round(((double) limit + (double) retries) * 100.0) / 100.0;
    }

    public ManualAccrualDigest copy() {
        return new ManualAccrualDigest(code, name, retries, reviewer, limit, description, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
