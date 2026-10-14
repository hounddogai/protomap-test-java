package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;

/** The record of a tiered amortization snapshot and its current status. */
public final class TieredAmortizationSnapshot {
    private final String code;
    private String name;
    private int endsAt;
    private double approvalLimit;
    private final double score;
    private TieredAmortizationSnapshotStatus status;

    public TieredAmortizationSnapshot(
            String code,
            String name,
            int endsAt,
            double approvalLimit,
            double score,
            TieredAmortizationSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getScore() {
        return score;
    }

    public TieredAmortizationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAmortizationSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredAmortizationSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredAmortizationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered amortization snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tiered amortization snapshot", code);
    }

    public double weightedExposure() {
        return Math.round(((double) endsAt + score) * 100.0) / 100.0;
    }

    public TieredAmortizationSnapshot copy() {
        return new TieredAmortizationSnapshot(code, name, endsAt, approvalLimit, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
