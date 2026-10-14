package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.text.Text;

/** A nexus digest. Its code is unique within a tenant. */
public final class NexusDigest {
    private final String code;
    private final String label;
    private final double taxRate;
    private final int sequence;
    private int endsAt;
    private final int expiresAt;
    private NexusDigestStatus status;

    public NexusDigest(
            String code,
            String label,
            double taxRate,
            int sequence,
            int endsAt,
            int expiresAt,
            NexusDigestStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.sequence = sequence;
        this.endsAt = endsAt;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public NexusDigestStatus getStatus() {
        return status;
    }

    public void setStatus(NexusDigestStatus status) {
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

    public boolean canMoveTo(NexusDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == NexusDigestStatus.APPROVED || next == NexusDigestStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == NexusDigestStatus.REJECTED || next == NexusDigestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedExposure() {
        return Math.round(taxRate * (double) endsAt * 100.0) / 100.0;
    }

    public NexusDigest copy() {
        return new NexusDigest(code, label, taxRate, sequence, endsAt, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
