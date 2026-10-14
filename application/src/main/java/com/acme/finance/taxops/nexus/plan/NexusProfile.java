package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.text.Text;

/** A nexus profile as the nexus team keeps it. */
public final class NexusProfile {
    private final String code;
    private final String label;
    private final String name;
    private final boolean archived;
    private final String invoiceRef;
    private final int tenorDays;
    private int startsAt;
    private final int attempts;
    private final double ceiling;
    private NexusProfileStatus status;

    public NexusProfile(
            String code,
            String label,
            String name,
            boolean archived,
            String invoiceRef,
            int tenorDays,
            int startsAt,
            int attempts,
            double ceiling,
            NexusProfileStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.archived = archived;
        this.invoiceRef = invoiceRef;
        this.tenorDays = tenorDays;
        this.startsAt = startsAt;
        this.attempts = attempts;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getCeiling() {
        return ceiling;
    }

    public NexusProfileStatus getStatus() {
        return status;
    }

    public void setStatus(NexusProfileStatus status) {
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

    public boolean canMoveTo(NexusProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NexusProfileStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == NexusProfileStatus.REVOKED || next == NexusProfileStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == NexusProfileStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NexusProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round((double) startsAt * (double) tenorDays * 100.0) / 100.0;
    }

    public NexusProfile copy() {
        return new NexusProfile(
                code,
                label,
                name,
                archived,
                invoiceRef,
                tenorDays,
                startsAt,
                attempts,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
