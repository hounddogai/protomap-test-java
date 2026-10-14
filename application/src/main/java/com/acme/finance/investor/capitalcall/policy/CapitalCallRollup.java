package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;

/** One capital call rollup, with what the planners need to act on it. */
public final class CapitalCallRollup {
    private final String code;
    private final String name;
    private final int capacity;
    private final double ratio;
    private int version;
    private final int graceDays;
    private final String invoiceRef;
    private int createdAt;
    private CapitalCallRollupStatus status;

    public CapitalCallRollup(
            String code,
            String name,
            int capacity,
            double ratio,
            int version,
            int graceDays,
            String invoiceRef,
            int createdAt,
            CapitalCallRollupStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.ratio = ratio;
        this.version = version;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRatio() {
        return ratio;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public CapitalCallRollupStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallRollupStatus status) {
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

    public boolean canMoveTo(CapitalCallRollupStatus next) {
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
                return next == CapitalCallRollupStatus.REJECTED || next == CapitalCallRollupStatus.WITHDRAWN;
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

    public void moveTo(CapitalCallRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round(((double) createdAt - (double) version) * 100.0) / 100.0;
    }

    public CapitalCallRollup copy() {
        return new CapitalCallRollup(code, name, capacity, ratio, version, graceDays, invoiceRef, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
