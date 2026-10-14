package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.text.Text;

/** A adaptive schedule assignment. Its code is unique within a tenant. */
public final class AdaptiveScheduleAssignment {
    private final String code;
    private String title;
    private int expiresAt;
    private double score;
    private final int graceDays;
    private AdaptiveScheduleAssignmentStatus status;

    public AdaptiveScheduleAssignment(
            String code,
            String title,
            int expiresAt,
            double score,
            int graceDays,
            AdaptiveScheduleAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.score = score;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public AdaptiveScheduleAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveScheduleAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveScheduleAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AdaptiveScheduleAssignmentStatus.DONE || next == AdaptiveScheduleAssignmentStatus.FAILED;
            }
            case DONE -> {
                return next == AdaptiveScheduleAssignmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveScheduleAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive schedule assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive schedule assignment", code);
    }

    public double adjustedVolume() {
        return Math.round(score * (double) expiresAt * 100.0) / 100.0;
    }

    public AdaptiveScheduleAssignment copy() {
        return new AdaptiveScheduleAssignment(code, title, expiresAt, score, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
