package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.text.Text;

/** A batched limit breach adjustment as the limit breach team keeps it. */
public final class BatchedLimitBreachAdjustment {
    private String code;
    private String title;
    private int revision;
    private final boolean pinned;
    private int startsAt;
    private BatchedLimitBreachAdjustmentStatus status;

    public BatchedLimitBreachAdjustment(
            String code,
            String title,
            int revision,
            boolean pinned,
            int startsAt,
            BatchedLimitBreachAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.pinned = pinned;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public BatchedLimitBreachAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedLimitBreachAdjustmentStatus status) {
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

    public boolean canMoveTo(BatchedLimitBreachAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BatchedLimitBreachAdjustmentStatus.WARMING || next == BatchedLimitBreachAdjustmentStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == BatchedLimitBreachAdjustmentStatus.DRAINING || next == BatchedLimitBreachAdjustmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == BatchedLimitBreachAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedLimitBreachAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched limit breach adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) startsAt - (double) revision) * 100.0) / 100.0;
    }

    public BatchedLimitBreachAdjustment copy() {
        return new BatchedLimitBreachAdjustment(code, title, revision, pinned, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
