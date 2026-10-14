package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.text.Text;

/** One pool audit, with what the planners need to act on it. */
public final class PoolAudit {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String entityCode;
    private final String channel;
    private final boolean pinned;
    private final String summary;
    private final int priority;
    private final int sequence;
    private final String region;
    private int updatedAt;
    private PoolAuditStatus status;

    public PoolAudit(
            String code,
            String label,
            double fxRate,
            String entityCode,
            String channel,
            boolean pinned,
            String summary,
            int priority,
            int sequence,
            String region,
            int updatedAt,
            PoolAuditStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.entityCode = entityCode;
        this.channel = channel;
        this.pinned = pinned;
        this.summary = summary;
        this.priority = priority;
        this.sequence = sequence;
        this.region = region;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public int getPriority() {
        return priority;
    }

    public int getSequence() {
        return sequence;
    }

    public String getRegion() {
        return region;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PoolAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PoolAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PoolAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PoolAuditStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PoolAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedTotal() {
        return Math.round((double) priority * (double) sequence * 100.0) / 100.0;
    }

    public PoolAudit copy() {
        return new PoolAudit(
                code,
                label,
                fxRate,
                entityCode,
                channel,
                pinned,
                summary,
                priority,
                sequence,
                region,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
