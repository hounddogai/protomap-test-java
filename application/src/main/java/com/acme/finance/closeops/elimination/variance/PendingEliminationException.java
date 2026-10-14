package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.text.Text;

/** A pending elimination exception. Its code is unique within a tenant. */
public final class PendingEliminationException {
    private final String code;
    private final String title;
    private int priority;
    private String fiscalPeriod;
    private final boolean pinned;
    private int batchSize;
    private final int windowDays;
    private PendingEliminationExceptionStatus status;

    public PendingEliminationException(
            String code,
            String title,
            int priority,
            String fiscalPeriod,
            boolean pinned,
            int batchSize,
            int windowDays,
            PendingEliminationExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.fiscalPeriod = fiscalPeriod;
        this.pinned = pinned;
        this.batchSize = batchSize;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public PendingEliminationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PendingEliminationExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingEliminationExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PendingEliminationExceptionStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PendingEliminationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending elimination exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending elimination exception", code);
    }

    public double effectiveValue() {
        return Math.round(((double) priority - (double) windowDays) * 100.0) / 100.0;
    }

    public PendingEliminationException copy() {
        return new PendingEliminationException(
                code,
                title,
                priority,
                fiscalPeriod,
                pinned,
                batchSize,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
