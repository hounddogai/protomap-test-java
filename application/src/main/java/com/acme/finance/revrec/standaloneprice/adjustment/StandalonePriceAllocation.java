package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a standalone price allocation and its current status. */
public final class StandalonePriceAllocation {
    private String code;
    private final String label;
    private final int priority;
    private final int quantity;
    private int expiresAt;
    private String summary;
    private StandalonePriceAllocationStatus status;

    public StandalonePriceAllocation(
            String code,
            String label,
            int priority,
            int quantity,
            int expiresAt,
            String summary,
            StandalonePriceAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.quantity = quantity;
        this.expiresAt = expiresAt;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public StandalonePriceAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceAllocationStatus status) {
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

    public boolean canMoveTo(StandalonePriceAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StandalonePriceAllocationStatus.APPROVED || next == StandalonePriceAllocationStatus.WITHDRAWN;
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

    public void moveTo(StandalonePriceAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "standalone price allocation", code);
    }

    public double weightedLoad() {
        return Math.round(((double) priority - (double) quantity) * 100.0) / 100.0;
    }

    public StandalonePriceAllocation copy() {
        return new StandalonePriceAllocation(code, label, priority, quantity, expiresAt, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
