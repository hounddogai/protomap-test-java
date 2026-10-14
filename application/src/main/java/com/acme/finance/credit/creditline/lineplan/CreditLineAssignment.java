package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;

/** The record of a credit line assignment and its current status. */
public final class CreditLineAssignment {
    private String code;
    private String title;
    private final double floorValue;
    private final double threshold;
    private String reviewer;
    private int expiresAt;
    private CreditLineAssignmentStatus status;

    public CreditLineAssignment(
            String code,
            String title,
            double floorValue,
            double threshold,
            String reviewer,
            int expiresAt,
            CreditLineAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.threshold = threshold;
        this.reviewer = reviewer;
        this.expiresAt = expiresAt;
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

    public double getFloorValue() {
        return floorValue;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public CreditLineAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineAssignmentStatus status) {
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

    public boolean canMoveTo(CreditLineAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CreditLineAssignmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(threshold * floorValue * 100.0) / 100.0;
    }

    public CreditLineAssignment copy() {
        return new CreditLineAssignment(code, title, floorValue, threshold, reviewer, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
