package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;

/** A policy breach adjustment. Its code is unique within a tenant. */
public final class PolicyBreachAdjustment {
    private String code;
    private String name;
    private int updatedAt;
    private final double score;
    private final int tenorDays;
    private int sequence;
    private PolicyBreachAdjustmentStatus status;

    public PolicyBreachAdjustment(
            String code,
            String name,
            int updatedAt,
            double score,
            int tenorDays,
            int sequence,
            PolicyBreachAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.score = score;
        this.tenorDays = tenorDays;
        this.sequence = sequence;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public PolicyBreachAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachAdjustmentStatus status) {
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

    public boolean canMoveTo(PolicyBreachAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PolicyBreachAdjustmentStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PolicyBreachAdjustmentStatus.COMPLETED || next == PolicyBreachAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "policy breach adjustment", code);
    }

    public double weightedValue() {
        return Math.round((score - (double) updatedAt) * 100.0) / 100.0;
    }

    public PolicyBreachAdjustment copy() {
        return new PolicyBreachAdjustment(code, name, updatedAt, score, tenorDays, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
