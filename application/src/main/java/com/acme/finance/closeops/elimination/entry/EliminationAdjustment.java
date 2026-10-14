package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.text.Text;

/** One elimination adjustment, with what the planners need to act on it. */
public final class EliminationAdjustment {
    private final String code;
    private final String label;
    private final double margin;
    private final double maximum;
    private int updatedAt;
    private final int graceDays;
    private EliminationAdjustmentStatus status;

    public EliminationAdjustment(
            String code,
            String label,
            double margin,
            double maximum,
            int updatedAt,
            int graceDays,
            EliminationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.maximum = maximum;
        this.updatedAt = updatedAt;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMargin() {
        return margin;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public EliminationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationAdjustmentStatus status) {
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

    public boolean canMoveTo(EliminationAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == EliminationAdjustmentStatus.DRAINING || next == EliminationAdjustmentStatus.STOPPED;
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

    public void moveTo(EliminationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) graceDays + (double) updatedAt) * 100.0) / 100.0;
    }

    public EliminationAdjustment copy() {
        return new EliminationAdjustment(code, label, margin, maximum, updatedAt, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
