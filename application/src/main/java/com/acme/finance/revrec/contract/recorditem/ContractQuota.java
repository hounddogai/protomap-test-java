package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.text.Text;

/** A contract quota as the contract team keeps it. */
public final class ContractQuota {
    private final String code;
    private final String name;
    private int createdAt;
    private final double score;
    private final boolean archived;
    private final double ratio;
    private ContractQuotaStatus status;

    public ContractQuota(
            String code,
            String name,
            int createdAt,
            double score,
            boolean archived,
            double ratio,
            ContractQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.score = score;
        this.archived = archived;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRatio() {
        return ratio;
    }

    public ContractQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ContractQuotaStatus status) {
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

    public boolean canMoveTo(ContractQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ContractQuotaStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == ContractQuotaStatus.IN_PROGRESS || next == ContractQuotaStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ContractQuotaStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ContractQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ContractQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) createdAt - ratio) * 100.0) / 100.0;
    }

    public ContractQuota copy() {
        return new ContractQuota(code, name, createdAt, score, archived, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
