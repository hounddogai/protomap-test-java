package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.text.Text;

/** A nexus audit as the nexus team keeps it. */
public final class NexusAudit {
    private final String code;
    private final String label;
    private final String source;
    private final double weight;
    private final int attempts;
    private final String locale;
    private final boolean active;
    private final int batchSize;
    private NexusAuditStatus status;

    public NexusAudit(
            String code,
            String label,
            String source,
            double weight,
            int attempts,
            String locale,
            boolean active,
            int batchSize,
            NexusAuditStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.weight = weight;
        this.attempts = attempts;
        this.locale = locale;
        this.active = active;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public double getWeight() {
        return weight;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isActive() {
        return active;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public NexusAuditStatus getStatus() {
        return status;
    }

    public void setStatus(NexusAuditStatus status) {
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

    public boolean canMoveTo(NexusAuditStatus next) {
        switch (status) {
            case IDLE -> {
                return next == NexusAuditStatus.READY || next == NexusAuditStatus.STOPPED;
            }
            case WARMING -> {
                return next == NexusAuditStatus.DRAINING || next == NexusAuditStatus.STOPPED;
            }
            case READY -> {
                return next == NexusAuditStatus.DRAINING || next == NexusAuditStatus.STOPPED;
            }
            case DRAINING -> {
                return next == NexusAuditStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(NexusAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveTotal() {
        return Math.round((weight + (double) attempts) * 100.0) / 100.0;
    }

    public NexusAudit copy() {
        return new NexusAudit(code, label, source, weight, attempts, locale, active, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
