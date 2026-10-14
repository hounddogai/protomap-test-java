package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.text.Text;

/** The record of a nexus quota and its current status. */
public final class NexusQuota {
    private String code;
    private String name;
    private final double discount;
    private int createdAt;
    private final String segment;
    private final int priority;
    private int version;
    private String entityCode;
    private NexusQuotaStatus status;

    public NexusQuota(
            String code,
            String name,
            double discount,
            int createdAt,
            String segment,
            int priority,
            int version,
            String entityCode,
            NexusQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.createdAt = createdAt;
        this.segment = segment;
        this.priority = priority;
        this.version = version;
        this.entityCode = entityCode;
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

    public double getDiscount() {
        return discount;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSegment() {
        return segment;
    }

    public int getPriority() {
        return priority;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public NexusQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(NexusQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == NexusQuotaStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NexusQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "nexus quota", code);
    }

    public double netValue() {
        return Math.round(discount * (double) version * 100.0) / 100.0;
    }

    public NexusQuota copy() {
        return new NexusQuota(code, name, discount, createdAt, segment, priority, version, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
