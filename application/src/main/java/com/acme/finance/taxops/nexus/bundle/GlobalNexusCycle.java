package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;

/** A global nexus cycle. Its code is unique within a tenant. */
public final class GlobalNexusCycle {
    private final String code;
    private final String name;
    private final String invoiceRef;
    private final int limit;
    private final double rate;
    private int expiresAt;
    private final int valueDate;
    private GlobalNexusCycleStatus status;

    public GlobalNexusCycle(
            String code,
            String name,
            String invoiceRef,
            int limit,
            double rate,
            int expiresAt,
            int valueDate,
            GlobalNexusCycleStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.limit = limit;
        this.rate = rate;
        this.expiresAt = expiresAt;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getLimit() {
        return limit;
    }

    public double getRate() {
        return rate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public GlobalNexusCycleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalNexusCycleStatus status) {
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

    public boolean canMoveTo(GlobalNexusCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == GlobalNexusCycleStatus.REVOKED || next == GlobalNexusCycleStatus.EXPIRED;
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

    public void moveTo(GlobalNexusCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global nexus cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global nexus cycle", code);
    }

    public double projectedVolume() {
        return Math.round(((double) limit - (double) expiresAt) * 100.0) / 100.0;
    }

    public GlobalNexusCycle copy() {
        return new GlobalNexusCycle(code, name, invoiceRef, limit, rate, expiresAt, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
