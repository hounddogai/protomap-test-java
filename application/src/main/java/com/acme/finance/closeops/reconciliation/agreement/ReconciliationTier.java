package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;

/** A reconciliation tier as the reconciliation team keeps it. */
public final class ReconciliationTier {
    private String code;
    private String name;
    private final double maximum;
    private String counterparty;
    private final double fxRate;
    private int revision;
    private ReconciliationTierStatus status;

    public ReconciliationTier(
            String code,
            String name,
            double maximum,
            String counterparty,
            double fxRate,
            int revision,
            ReconciliationTierStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.fxRate = fxRate;
        this.revision = revision;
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

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ReconciliationTierStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationTierStatus status) {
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

    public boolean canMoveTo(ReconciliationTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ReconciliationTierStatus.REJECTED || next == ReconciliationTierStatus.WITHDRAWN;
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

    public void moveTo(ReconciliationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "reconciliation tier", code);
    }

    public double adjustedVolume() {
        return Math.round((fxRate + maximum) * 100.0) / 100.0;
    }

    public ReconciliationTier copy() {
        return new ReconciliationTier(code, name, maximum, counterparty, fxRate, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
