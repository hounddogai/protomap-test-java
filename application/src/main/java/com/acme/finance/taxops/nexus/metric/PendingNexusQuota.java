package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.text.Text;

/** A pending nexus quota. Its code is unique within a tenant. */
public final class PendingNexusQuota {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private int createdAt;
    private final boolean pinned;
    private int version;
    private final double interestRate;
    private final int valueDate;
    private final String ownerId;
    private final double amount;
    private PendingNexusQuotaStatus status;

    public PendingNexusQuota(
            String code,
            String name,
            double approvalLimit,
            int createdAt,
            boolean pinned,
            int version,
            double interestRate,
            int valueDate,
            String ownerId,
            double amount,
            PendingNexusQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.pinned = pinned;
        this.version = version;
        this.interestRate = interestRate;
        this.valueDate = valueDate;
        this.ownerId = ownerId;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public PendingNexusQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PendingNexusQuotaStatus status) {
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

    public boolean canMoveTo(PendingNexusQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingNexusQuotaStatus.WARMING;
            }
            case WARMING -> {
                return next == PendingNexusQuotaStatus.READY || next == PendingNexusQuotaStatus.STOPPED;
            }
            case READY -> {
                return next == PendingNexusQuotaStatus.DRAINING;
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

    public void moveTo(PendingNexusQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending nexus quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round(((double) valueDate + (double) createdAt) * 100.0) / 100.0;
    }

    public PendingNexusQuota copy() {
        return new PendingNexusQuota(
                code,
                name,
                approvalLimit,
                createdAt,
                pinned,
                version,
                interestRate,
                valueDate,
                ownerId,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
