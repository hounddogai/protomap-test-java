package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.text.Text;

/** The record of a contract estimate and its current status. */
public final class ContractEstimate {
    private final String code;
    private final String name;
    private String ownerId;
    private final double score;
    private final double margin;
    private int createdAt;
    private String costCenter;
    private ContractEstimateStatus status;

    public ContractEstimate(
            String code,
            String name,
            String ownerId,
            double score,
            double margin,
            int createdAt,
            String costCenter,
            ContractEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.score = score;
        this.margin = margin;
        this.createdAt = createdAt;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getScore() {
        return score;
    }

    public double getMargin() {
        return margin;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public ContractEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ContractEstimateStatus status) {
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

    public boolean canMoveTo(ContractEstimateStatus next) {
        switch (status) {
            case NEW -> {
                return next == ContractEstimateStatus.FAILED;
            }
            case QUEUED -> {
                return next == ContractEstimateStatus.DONE;
            }
            case RUNNING -> {
                return next == ContractEstimateStatus.DONE || next == ContractEstimateStatus.FAILED;
            }
            case DONE -> {
                return next == ContractEstimateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ContractEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((margin - score) * 100.0) / 100.0;
    }

    public ContractEstimate copy() {
        return new ContractEstimate(code, name, ownerId, score, margin, createdAt, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
