package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.text.Text;

/** A filing target. Its code is unique within a tenant. */
public final class FilingTarget {
    private final String code;
    private String name;
    private final double budget;
    private int expiresAt;
    private int capacity;
    private final int durationMinutes;
    private String invoiceRef;
    private int version;
    private FilingTargetStatus status;

    public FilingTarget(
            String code,
            String name,
            double budget,
            int expiresAt,
            int capacity,
            int durationMinutes,
            String invoiceRef,
            int version,
            FilingTargetStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.expiresAt = expiresAt;
        this.capacity = capacity;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
        this.version = version;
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

    public double getBudget() {
        return budget;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public FilingTargetStatus getStatus() {
        return status;
    }

    public void setStatus(FilingTargetStatus status) {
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

    public boolean canMoveTo(FilingTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FilingTargetStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FilingTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) durationMinutes - (double) version) * 100.0) / 100.0;
    }

    public FilingTarget copy() {
        return new FilingTarget(code, name, budget, expiresAt, capacity, durationMinutes, invoiceRef, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
