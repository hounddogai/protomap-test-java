package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.text.Text;

/** The record of a contract variance and its current status. */
public final class ContractVariance {
    private final String code;
    private String label;
    private final int limit;
    private int expiresAt;
    private int windowDays;
    private final int capacity;
    private String costCenter;
    private int version;
    private final String source;
    private final boolean approved;
    private ContractVarianceStatus status;

    public ContractVariance(
            String code,
            String label,
            int limit,
            int expiresAt,
            int windowDays,
            int capacity,
            String costCenter,
            int version,
            String source,
            boolean approved,
            ContractVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.expiresAt = expiresAt;
        this.windowDays = windowDays;
        this.capacity = capacity;
        this.costCenter = costCenter;
        this.version = version;
        this.source = source;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSource() {
        return source;
    }

    public boolean isApproved() {
        return approved;
    }

    public ContractVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ContractVarianceStatus status) {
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

    public boolean canMoveTo(ContractVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ContractVarianceStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ContractVarianceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ContractVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) capacity + (double) expiresAt) * 100.0) / 100.0;
    }

    public ContractVariance copy() {
        return new ContractVariance(
                code,
                label,
                limit,
                expiresAt,
                windowDays,
                capacity,
                costCenter,
                version,
                source,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
