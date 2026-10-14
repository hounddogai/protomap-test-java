package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;

/** A nexus target as the nexus team keeps it. */
public final class NexusTarget {
    private final String code;
    private final String title;
    private final String entityCode;
    private int updatedAt;
    private final String channel;
    private final int createdAt;
    private final String counterparty;
    private final int retries;
    private NexusTargetStatus status;

    public NexusTarget(
            String code,
            String title,
            String entityCode,
            int updatedAt,
            String channel,
            int createdAt,
            String counterparty,
            int retries,
            NexusTargetStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.updatedAt = updatedAt;
        this.channel = channel;
        this.createdAt = createdAt;
        this.counterparty = counterparty;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getChannel() {
        return channel;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getRetries() {
        return retries;
    }

    public NexusTargetStatus getStatus() {
        return status;
    }

    public void setStatus(NexusTargetStatus status) {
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

    public boolean canMoveTo(NexusTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NexusTargetStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(NexusTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netValue() {
        return Math.round((double) createdAt * (double) retries * 100.0) / 100.0;
    }

    public NexusTarget copy() {
        return new NexusTarget(code, title, entityCode, updatedAt, channel, createdAt, counterparty, retries, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
