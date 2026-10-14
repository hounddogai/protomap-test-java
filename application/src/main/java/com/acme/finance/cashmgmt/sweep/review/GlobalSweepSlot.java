package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;

/** The record of a global sweep slot and its current status. */
public final class GlobalSweepSlot {
    private final String code;
    private final String name;
    private final String currency;
    private final String externalRef;
    private final double score;
    private int version;
    private GlobalSweepSlotStatus status;

    public GlobalSweepSlot(
            String code,
            String name,
            String currency,
            String externalRef,
            double score,
            int version,
            GlobalSweepSlotStatus status) {
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.externalRef = externalRef;
        this.score = score;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCurrency() {
        return currency;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getScore() {
        return score;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public GlobalSweepSlotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSweepSlotStatus status) {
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

    public boolean canMoveTo(GlobalSweepSlotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == GlobalSweepSlotStatus.STOPPED;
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
                return next == GlobalSweepSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalSweepSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global sweep slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) version + score) * 100.0) / 100.0;
    }

    public GlobalSweepSlot copy() {
        return new GlobalSweepSlot(code, name, currency, externalRef, score, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
