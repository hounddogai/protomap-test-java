package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.text.Text;

/** A attestation segment. Its code is unique within a tenant. */
public final class AttestationSegment {
    private final String code;
    private final String name;
    private final double fxRate;
    private final double minimum;
    private final String entityCode;
    private final boolean archived;
    private int createdAt;
    private final String channel;
    private final String title;
    private final String counterparty;
    private AttestationSegmentStatus status;

    public AttestationSegment(
            String code,
            String name,
            double fxRate,
            double minimum,
            String entityCode,
            boolean archived,
            int createdAt,
            String channel,
            String title,
            String counterparty,
            AttestationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.minimum = minimum;
        this.entityCode = entityCode;
        this.archived = archived;
        this.createdAt = createdAt;
        this.channel = channel;
        this.title = title;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChannel() {
        return channel;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public AttestationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationSegmentStatus status) {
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

    public boolean canMoveTo(AttestationSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AttestationSegmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AttestationSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AttestationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round((minimum - fxRate) * 100.0) / 100.0;
    }

    public AttestationSegment copy() {
        return new AttestationSegment(
                code,
                name,
                fxRate,
                minimum,
                entityCode,
                archived,
                createdAt,
                channel,
                title,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
