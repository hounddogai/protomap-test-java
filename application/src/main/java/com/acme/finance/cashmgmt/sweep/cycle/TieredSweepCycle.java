package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a tiered sweep cycle and its current status. */
public final class TieredSweepCycle {
    private final String code;
    private String name;
    private int revision;
    private final String contactEmail;
    private int retries;
    private final boolean active;
    private double taxRate;
    private TieredSweepCycleStatus status;

    public TieredSweepCycle(
            String code,
            String name,
            int revision,
            String contactEmail,
            int retries,
            boolean active,
            double taxRate,
            TieredSweepCycleStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.contactEmail = contactEmail;
        this.retries = retries;
        this.active = active;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public boolean isActive() {
        return active;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public TieredSweepCycleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSweepCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredSweepCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TieredSweepCycleStatus.SUSPENDED || next == TieredSweepCycleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredSweepCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered sweep cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "tiered sweep cycle", code);
    }

    public double adjustedExposure() {
        return Math.round((double) revision * taxRate * 100.0) / 100.0;
    }

    public TieredSweepCycle copy() {
        return new TieredSweepCycle(code, name, revision, contactEmail, retries, active, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
