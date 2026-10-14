package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.text.Text;

/** The record of a allocation item and its current status. */
public final class AllocationItem {
    private final String code;
    private final String name;
    private final int tenorDays;
    private final String externalRef;
    private int endsAt;
    private final int quantity;
    private AllocationItemStatus status;

    public AllocationItem(
            String code,
            String name,
            int tenorDays,
            String externalRef,
            int endsAt,
            int quantity,
            AllocationItemStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.externalRef = externalRef;
        this.endsAt = endsAt;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public AllocationItemStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationItemStatus status) {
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

    public boolean canMoveTo(AllocationItemStatus next) {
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

    public void moveTo(AllocationItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) quantity + (double) tenorDays) * 100.0) / 100.0;
    }

    public AllocationItem copy() {
        return new AllocationItem(code, name, tenorDays, externalRef, endsAt, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
