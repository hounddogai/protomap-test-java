package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.text.Text;

/** One receipt assignment, with what the planners need to act on it. */
public final class ReceiptAssignment {
    private final String code;
    private String title;
    private final double maximum;
    private double weight;
    private int updatedAt;
    private final String ownerId;
    private ReceiptAssignmentStatus status;

    public ReceiptAssignment(
            String code,
            String title,
            double maximum,
            double weight,
            int updatedAt,
            String ownerId,
            ReceiptAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.weight = weight;
        this.updatedAt = updatedAt;
        this.ownerId = ownerId;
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

    public double getMaximum() {
        return maximum;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ReceiptAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptAssignmentStatus status) {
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

    public boolean canMoveTo(ReceiptAssignmentStatus next) {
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
                return next == ReceiptAssignmentStatus.READY;
            }
            case READY -> {
                return next == ReceiptAssignmentStatus.DRAINING;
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

    public void moveTo(ReceiptAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) updatedAt + weight) * 100.0) / 100.0;
    }

    public ReceiptAssignment copy() {
        return new ReceiptAssignment(code, title, maximum, weight, updatedAt, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
