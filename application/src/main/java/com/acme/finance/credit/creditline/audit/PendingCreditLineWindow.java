package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;

/** A pending credit line window. Its code is unique within a tenant. */
public final class PendingCreditLineWindow {
    private String code;
    private String title;
    private int createdAt;
    private final String summary;
    private int batchSize;
    private final double ratio;
    private PendingCreditLineWindowStatus status;

    public PendingCreditLineWindow(
            String code,
            String title,
            int createdAt,
            String summary,
            int batchSize,
            double ratio,
            PendingCreditLineWindowStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.summary = summary;
        this.batchSize = batchSize;
        this.ratio = ratio;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getRatio() {
        return ratio;
    }

    public PendingCreditLineWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCreditLineWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingCreditLineWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PendingCreditLineWindowStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == PendingCreditLineWindowStatus.IN_PROGRESS || next == PendingCreditLineWindowStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == PendingCreditLineWindowStatus.COMPLETED || next == PendingCreditLineWindowStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingCreditLineWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending credit line window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) createdAt - ratio) * 100.0) / 100.0;
    }

    public PendingCreditLineWindow copy() {
        return new PendingCreditLineWindow(code, title, createdAt, summary, batchSize, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
