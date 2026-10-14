package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.text.Text;

/** A nexus plan. Its code is unique within a tenant. */
public final class NexusPlan {
    private String code;
    private String label;
    private int createdAt;
    private final String description;
    private String segment;
    private final String counterparty;
    private final String timezone;
    private final String category;
    private final String ownerId;
    private NexusPlanStatus status;

    public NexusPlan(
            String code,
            String label,
            int createdAt,
            String description,
            String segment,
            String counterparty,
            String timezone,
            String category,
            String ownerId,
            NexusPlanStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.description = description;
        this.segment = segment;
        this.counterparty = counterparty;
        this.timezone = timezone;
        this.category = category;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public NexusPlanStatus getStatus() {
        return status;
    }

    public void setStatus(NexusPlanStatus status) {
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

    public boolean canMoveTo(NexusPlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NexusPlanStatus.GRANTED;
            }
            case GRANTED -> {
                return next == NexusPlanStatus.REVOKED || next == NexusPlanStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public NexusPlan copy() {
        return new NexusPlan(
                code,
                label,
                createdAt,
                description,
                segment,
                counterparty,
                timezone,
                category,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
