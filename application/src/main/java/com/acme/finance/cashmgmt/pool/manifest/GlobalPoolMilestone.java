package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;

/** One global pool milestone, with what the planners need to act on it. */
public final class GlobalPoolMilestone {
    private final String code;
    private final String label;
    private final double minimum;
    private final String title;
    private final int batchSize;
    private GlobalPoolMilestoneStatus status;

    public GlobalPoolMilestone(
            String code,
            String label,
            double minimum,
            String title,
            int batchSize,
            GlobalPoolMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.title = title;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public GlobalPoolMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPoolMilestoneStatus status) {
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

    public boolean canMoveTo(GlobalPoolMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                return next == GlobalPoolMilestoneStatus.WARMING;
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(GlobalPoolMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global pool milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global pool milestone", code);
    }

    public double projectedExposure() {
        return Math.round(minimum * (double) batchSize * 100.0) / 100.0;
    }

    public GlobalPoolMilestone copy() {
        return new GlobalPoolMilestone(code, label, minimum, title, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
