package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.text.Text;

/** The record of a legacy elimination tier and its current status. */
public final class LegacyEliminationTier {
    private String code;
    private String name;
    private final String costCenter;
    private int sequence;
    private final boolean pinned;
    private LegacyEliminationTierStatus status;

    public LegacyEliminationTier(
            String code,
            String name,
            String costCenter,
            int sequence,
            boolean pinned,
            LegacyEliminationTierStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.sequence = sequence;
        this.pinned = pinned;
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

    public String getCostCenter() {
        return costCenter;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public boolean isPinned() {
        return pinned;
    }

    public LegacyEliminationTierStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyEliminationTierStatus status) {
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

    public boolean canMoveTo(LegacyEliminationTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyEliminationTierStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LegacyEliminationTierStatus.REVOKED || next == LegacyEliminationTierStatus.EXPIRED;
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

    public void moveTo(LegacyEliminationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy elimination tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public LegacyEliminationTier copy() {
        return new LegacyEliminationTier(code, name, costCenter, sequence, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
