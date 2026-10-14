package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.text.Text;

/** A allocation snapshot. Its code is unique within a tenant. */
public final class AllocationSnapshot {
    private String code;
    private String title;
    private String locale;
    private int capacity;
    private final double ratio;
    private AllocationSnapshotStatus status;

    public AllocationSnapshot(
            String code,
            String title,
            String locale,
            int capacity,
            double ratio,
            AllocationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.capacity = capacity;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getRatio() {
        return ratio;
    }

    public AllocationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationSnapshotStatus status) {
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

    public boolean canMoveTo(AllocationSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AllocationSnapshotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AllocationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedLoad() {
        return Math.round((double) capacity * ratio * 100.0) / 100.0;
    }

    public AllocationSnapshot copy() {
        return new AllocationSnapshot(code, title, locale, capacity, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
