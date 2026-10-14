package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.text.Text;

/** A standalone price ledger. Its code is unique within a tenant. */
public final class StandalonePriceLedger {
    private final String code;
    private String name;
    private String externalRef;
    private int capacity;
    private final double discount;
    private StandalonePriceLedgerStatus status;

    public StandalonePriceLedger(
            String code,
            String name,
            String externalRef,
            int capacity,
            double discount,
            StandalonePriceLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.capacity = capacity;
        this.discount = discount;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getDiscount() {
        return discount;
    }

    public StandalonePriceLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceLedgerStatus status) {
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

    public boolean canMoveTo(StandalonePriceLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == StandalonePriceLedgerStatus.REJECTED || next == StandalonePriceLedgerStatus.WITHDRAWN;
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

    public void moveTo(StandalonePriceLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round((double) capacity * discount * 100.0) / 100.0;
    }

    public StandalonePriceLedger copy() {
        return new StandalonePriceLedger(code, name, externalRef, capacity, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
