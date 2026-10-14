package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.text.Text;

/** One nav checkpoint, with what the planners need to act on it. */
public final class NavCheckpoint {
    private final String code;
    private String label;
    private int valueDate;
    private int capacity;
    private double score;
    private NavCheckpointStatus status;

    public NavCheckpoint(
            String code,
            String label,
            int valueDate,
            int capacity,
            double score,
            NavCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.capacity = capacity;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public NavCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(NavCheckpointStatus status) {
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

    public boolean canMoveTo(NavCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == NavCheckpointStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == NavCheckpointStatus.COMPLETED || next == NavCheckpointStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == NavCheckpointStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NavCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round(((double) valueDate - score) * 100.0) / 100.0;
    }

    public NavCheckpoint copy() {
        return new NavCheckpoint(code, label, valueDate, capacity, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
