package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.text.Text;

/** A capital call threshold. Its code is unique within a tenant. */
public final class CapitalCallThreshold {
    private final String code;
    private final String label;
    private final String counterparty;
    private final int attempts;
    private final int tenorDays;
    private final String ownerId;
    private CapitalCallThresholdStatus status;

    public CapitalCallThreshold(
            String code,
            String label,
            String counterparty,
            int attempts,
            int tenorDays,
            String ownerId,
            CapitalCallThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.attempts = attempts;
        this.tenorDays = tenorDays;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public CapitalCallThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallThresholdStatus status) {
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

    public boolean canMoveTo(CapitalCallThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CapitalCallThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedExposure() {
        return Math.round((double) tenorDays * (double) attempts * 100.0) / 100.0;
    }

    public CapitalCallThreshold copy() {
        return new CapitalCallThreshold(code, label, counterparty, attempts, tenorDays, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
