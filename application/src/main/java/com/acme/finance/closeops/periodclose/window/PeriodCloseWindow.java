package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;

/** The record of a period close window and its current status. */
public final class PeriodCloseWindow {
    private String code;
    private final String name;
    private final double maximum;
    private double score;
    private final double approvalLimit;
    private int endsAt;
    private final int batchSize;
    private PeriodCloseWindowStatus status;

    public PeriodCloseWindow(
            String code,
            String name,
            double maximum,
            double score,
            double approvalLimit,
            int endsAt,
            int batchSize,
            PeriodCloseWindowStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.score = score;
        this.approvalLimit = approvalLimit;
        this.endsAt = endsAt;
        this.batchSize = batchSize;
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

    public double getMaximum() {
        return maximum;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public PeriodCloseWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseWindowStatus status) {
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

    public boolean canMoveTo(PeriodCloseWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PeriodCloseWindowStatus.STOPPED;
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

    public void moveTo(PeriodCloseWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "period close window", code);
    }

    public double weightedExposure() {
        return Math.round(maximum * score * 100.0) / 100.0;
    }

    public PeriodCloseWindow copy() {
        return new PeriodCloseWindow(code, name, maximum, score, approvalLimit, endsAt, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
