package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.text.Text;

/** One pool allocation, with what the planners need to act on it. */
public final class PoolAllocation {
    private String code;
    private String title;
    private String entityCode;
    private final int retries;
    private int startsAt;
    private PoolAllocationStatus status;

    public PoolAllocation(
            String code,
            String title,
            String entityCode,
            int retries,
            int startsAt,
            PoolAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.retries = retries;
        this.startsAt = startsAt;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public PoolAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PoolAllocationStatus status) {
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

    public boolean canMoveTo(PoolAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PoolAllocationStatus.APPROVED;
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

    public void moveTo(PoolAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) startsAt - (double) retries) * 100.0) / 100.0;
    }

    public PoolAllocation copy() {
        return new PoolAllocation(code, title, entityCode, retries, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
